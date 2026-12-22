/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.profile;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.time.Instant;
import java.util.List;
import java.util.Optional;


public final class ProfileTextureBindingRepository {

    public record Binding(String profileId, String slot, long assetId, String skinModel, Instant updatedAt) {
    }

    private final DatabaseManager database;

    public ProfileTextureBindingRepository(DatabaseManager database) {
        this.database = database;
    }

    public Optional<Binding> find(String profileId, String slot) {
        return Optional.ofNullable(Jdbc.queryOne(database,
                resultSet -> new Binding(
                        resultSet.getString("profile_id"),
                        resultSet.getString("slot"),
                        resultSet.getLong("asset_id"),
                        resultSet.getString("skin_model"),
                        Jdbc.readInstant(resultSet, "updated_at")),
                "SELECT profile_id, slot, asset_id, skin_model, updated_at"
                        + " FROM profile_texture_bindings WHERE profile_id = ? AND slot = ?",
                profileId, slot));
    }

    public void upsert(String profileId, String slot, long assetId, String skinModel, Instant now) {
        Jdbc.update(database,
                "DELETE FROM profile_texture_bindings WHERE profile_id = ? AND slot = ?",
                profileId, slot);
        Jdbc.update(database,
                "INSERT INTO profile_texture_bindings (profile_id, slot, asset_id, skin_model, updated_at)"
                        + " VALUES (?, ?, ?, ?, ?)",
                profileId, slot, assetId, skinModel, Jdbc.writeInstant(now));
    }

    public int remove(String profileId, String slot) {
        return Jdbc.update(database,
                "DELETE FROM profile_texture_bindings WHERE profile_id = ? AND slot = ?",
                profileId, slot);
    }

    public int removeByProfile(String profileId) {
        return Jdbc.update(database,
                "DELETE FROM profile_texture_bindings WHERE profile_id = ?", profileId);
    }

    public int removeByAsset(long assetId) {
        return Jdbc.update(database,
                "DELETE FROM profile_texture_bindings WHERE asset_id = ?", assetId);
    }

    public List<Binding> findByAsset(long assetId) {
        return Jdbc.queryMany(database,
                resultSet -> new Binding(
                        resultSet.getString("profile_id"),
                        resultSet.getString("slot"),
                        resultSet.getLong("asset_id"),
                        resultSet.getString("skin_model"),
                        Jdbc.readInstant(resultSet, "updated_at")),
                "SELECT profile_id, slot, asset_id, skin_model, updated_at"
                        + " FROM profile_texture_bindings WHERE asset_id = ? ORDER BY profile_id, slot",
                assetId);
    }
}
