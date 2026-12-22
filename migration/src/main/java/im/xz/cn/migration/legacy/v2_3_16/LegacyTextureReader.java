/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration.legacy.v2_3_16;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


public final class LegacyTextureReader {

    private static final String TEXTURE_COLUMNS =
            "id, user_id, type, hash, alias, original_name, size, content_type, created_at,"
                    + " reference_type, ref_owner_id";

    private final DatabaseManager database;

    public LegacyTextureReader(DatabaseManager database) {
        this.database = database;
    }

    public List<LegacyTexture> readAllTextures() {
        return Jdbc.queryMany(database, LegacyTextureReader::mapTexture,
                "SELECT " + TEXTURE_COLUMNS + " FROM textures ORDER BY created_at, id");
    }

    public Optional<LegacyTexture> findById(String textureId) {
        return Optional.ofNullable(Jdbc.queryOne(database, LegacyTextureReader::mapTexture,
                "SELECT " + TEXTURE_COLUMNS + " FROM textures WHERE id = ?", textureId));
    }

    public List<LegacyVisibility> readPublicVisibility() {
        return Jdbc.queryMany(database, resultSet -> new LegacyVisibility(
                resultSet.getString("id"),
                resultSet.getString("user_id"),
                resultSet.getString("texture_id"),
                resultSet.getInt("is_public") == 1,
                resultSet.getString("created_at")
        ), "SELECT id, user_id, texture_id, is_public, created_at FROM texture_visibility"
                + " WHERE is_public = 1 ORDER BY created_at, id");
    }

    public List<LegacyInteraction> readLikes() {
        return Jdbc.queryMany(database, resultSet -> new LegacyInteraction(
                resultSet.getString("id"),
                resultSet.getString("user_id"),
                resultSet.getString("texture_id"),
                resultSet.getString("created_at")
        ), "SELECT id, user_id, texture_id, created_at FROM texture_likes ORDER BY created_at, id");
    }

    public List<LegacyInteraction> readFavorites() {
        return Jdbc.queryMany(database, resultSet -> new LegacyInteraction(
                resultSet.getString("id"),
                resultSet.getString("user_id"),
                resultSet.getString("texture_id"),
                resultSet.getString("created_at")
        ), "SELECT id, user_id, texture_id, created_at FROM texture_favorites ORDER BY created_at, id");
    }

    
    public List<LegacyFavoriteAlias> readFavoriteAliases() {
        return Jdbc.queryMany(database, resultSet -> new LegacyFavoriteAlias(
                resultSet.getString("user_id"),
                resultSet.getString("texture_id"),
                resultSet.getString("alias")
        ), "SELECT user_id, texture_id, alias FROM texture_favorites"
                + " WHERE alias IS NOT NULL AND alias <> '' ORDER BY created_at, id");
    }

    public List<LegacyFriendShare> readFriendShares() {
        return Jdbc.queryMany(database, resultSet -> new LegacyFriendShare(
                resultSet.getString("id"),
                resultSet.getString("owner_id"),
                resultSet.getString("friend_id"),
                resultSet.getString("texture_id"),
                resultSet.getString("created_at")
        ), "SELECT id, owner_id, friend_id, texture_id, created_at FROM friend_shared_textures"
                + " ORDER BY created_at, id");
    }

    private static LegacyTexture mapTexture(ResultSet resultSet) throws SQLException {
        Object size = resultSet.getObject("size");
        return new LegacyTexture(
                resultSet.getString("id"),
                resultSet.getString("user_id"),
                resultSet.getString("type"),
                resultSet.getString("hash"),
                resultSet.getString("alias"),
                resultSet.getString("original_name"),
                size == null ? null : ((Number) size).longValue(),
                resultSet.getString("content_type"),
                resultSet.getString("created_at"),
                resultSet.getString("reference_type"),
                resultSet.getString("ref_owner_id")
        );
    }

    
    public record LegacyVisibility(String id, String userId, String textureId, boolean isPublic,
                                   String createdAt) {
    }

    
    public record LegacyInteraction(String id, String userId, String textureId, String createdAt) {
    }

    public record LegacyFavoriteAlias(String userId, String textureId, String alias) {
    }

    
    public record LegacyFriendShare(String id, String ownerId, String friendId, String textureId,
                                    String createdAt) {
    }
}
