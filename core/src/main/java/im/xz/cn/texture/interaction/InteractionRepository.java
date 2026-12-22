/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.interaction;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;


public final class InteractionRepository {

    private final DatabaseManager database;

    public InteractionRepository(DatabaseManager database) {
        this.database = database;
    }

    
    public void like(String userId, long publicationId, java.time.Instant now) {
        if (hasLike(userId, publicationId)) {
            return;
        }
        try {
            Jdbc.update(database,
                    "INSERT INTO publication_likes (user_id, publication_id, created_at) VALUES (?, ?, ?)",
                    userId, publicationId, Jdbc.writeInstant(now));
        } catch (RuntimeException error) {
            if (!DatabaseManager.isDuplicateKeyViolation(error)) {
                throw error;
            }
        }
    }

    public void unlike(String userId, long publicationId) {
        Jdbc.update(database,
                "DELETE FROM publication_likes WHERE user_id = ? AND publication_id = ?",
                userId, publicationId);
    }

    public boolean hasLike(String userId, long publicationId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM publication_likes WHERE user_id = ? AND publication_id = ?",
                userId, publicationId) > 0;
    }

    
    public void favorite(String userId, long publicationId, java.time.Instant now) {
        if (hasFavorite(userId, publicationId)) {
            return;
        }
        try {
            Jdbc.update(database,
                    "INSERT INTO publication_favorites (user_id, publication_id, created_at) VALUES (?, ?, ?)",
                    userId, publicationId, Jdbc.writeInstant(now));
        } catch (RuntimeException error) {
            if (!DatabaseManager.isDuplicateKeyViolation(error)) {
                throw error;
            }
        }
    }

    public void unfavorite(String userId, long publicationId) {
        Jdbc.update(database,
                "DELETE FROM publication_favorites WHERE user_id = ? AND publication_id = ?",
                userId, publicationId);
    }

    public boolean hasFavorite(String userId, long publicationId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM publication_favorites WHERE user_id = ? AND publication_id = ?",
                userId, publicationId) > 0;
    }

    public long countLikes(long publicationId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM publication_likes WHERE publication_id = ?", publicationId);
    }

    public long countFavorites(long publicationId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM publication_favorites WHERE publication_id = ?", publicationId);
    }

    public InteractionCounts counts(long publicationId) {
        return new InteractionCounts(countLikes(publicationId), countFavorites(publicationId));
    }

    public long countFavoritesByUser(String userId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM publication_favorites WHERE user_id = ?", userId);
    }
}
