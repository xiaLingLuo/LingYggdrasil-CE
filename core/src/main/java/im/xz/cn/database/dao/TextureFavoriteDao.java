/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.database.dao;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.logging.logApi;
import im.xz.cn.common.TimeUtil;

import java.util.*;

public class TextureFavoriteDao {
    private static final logApi log = logApi.getLogger(TextureFavoriteDao.class);
    private final DatabaseManager db;

    public TextureFavoriteDao(DatabaseManager db) {
        this.db = db;
    }

    public boolean exists(String userId, String textureId) {
        var row = db.executeQuerySingle("SELECT COUNT(*) AS cnt FROM texture_favorites WHERE user_id = ? AND texture_id = ?", userId, textureId);
        if (row != null && row.get("cnt") != null) {
            return ((Number) row.get("cnt")).intValue() > 0;
        }
        return false;
    }

    public void favorite(String userId, String textureId, String alias) {
        try {
            String id = UUID.randomUUID().toString();
            String now = TimeUtil.now();
            db.executeUpdate("INSERT INTO texture_favorites (id, user_id, texture_id, alias, created_at) VALUES (?, ?, ?, ?, ?)", id, userId, textureId, alias, now);
        } catch (RuntimeException e) {
            if (!DatabaseManager.isDuplicateKeyViolation(e)) throw e;
            log.warn("[TextureFavoriteDao] favorite failed (likely duplicate): {}", e.getMessage(), e);
        }
    }

    public void unfavorite(String userId, String textureId) {
        db.executeUpdate("DELETE FROM texture_favorites WHERE user_id = ? AND texture_id = ?", userId, textureId);
    }

    public void updateAlias(String userId, String textureId, String alias) {
        db.executeUpdate("UPDATE texture_favorites SET alias = ? WHERE user_id = ? AND texture_id = ?", alias, userId, textureId);
    }

    public List<Map<String, Object>> findByUserId(String userId) {
        return db.executeQuery(
            "SELECT f.*, t.type, t.hash, t.original_name, t.size, t.content_type, t.alias AS texture_alias, u.nickname AS owner_nickname, u.username AS owner_username " +
            "FROM texture_favorites f " +
            "JOIN textures t ON f.texture_id = t.id " +
            "LEFT JOIN users u ON t.user_id = u.id " +
            "WHERE f.user_id = ? ORDER BY f.created_at DESC", userId);
    }

    public int countByUserId(String userId) {
        var row = db.executeQuerySingle("SELECT COUNT(*) AS cnt FROM texture_favorites WHERE user_id = ?", userId);
        if (row != null && row.get("cnt") != null) {
            return ((Number) row.get("cnt")).intValue();
        }
        return 0;
    }

    public Set<String> findFavoriteTextureIds(String userId) {
        var rows = db.executeQuery("SELECT texture_id FROM texture_favorites WHERE user_id = ?", userId);
        Set<String> ids = new HashSet<>();
        for (var row : rows) {
            ids.add(String.valueOf(row.get("texture_id")));
        }
        return ids;
    }

    public Map<String, Integer> batchCountByTextures(List<String> textureIds) {
        Map<String, Integer> result = new LinkedHashMap<>();
        if (textureIds == null || textureIds.isEmpty()) return result;
        int batchSize = 500;
        for (int offset = 0; offset < textureIds.size(); offset += batchSize) {
            int end = Math.min(offset + batchSize, textureIds.size());
            List<String> batch = textureIds.subList(offset, end);
            StringBuilder placeholders = new StringBuilder();
            for (int i = 0; i < batch.size(); i++) {
                if (i > 0) placeholders.append(",");
                placeholders.append("?");
            }
            var rows = db.executeQuery("SELECT texture_id, COUNT(*) AS cnt FROM texture_favorites WHERE texture_id IN (" + placeholders + ") GROUP BY texture_id", batch.toArray());
            for (var row : rows) {
                result.put(String.valueOf(row.get("texture_id")), ((Number) row.get("cnt")).intValue());
            }
        }
        return result;
    }
}
