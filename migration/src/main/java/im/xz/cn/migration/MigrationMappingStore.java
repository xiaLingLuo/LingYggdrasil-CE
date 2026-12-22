/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.time.Instant;
import java.util.Optional;


public final class MigrationMappingStore {

    private final DatabaseManager database;

    public MigrationMappingStore(DatabaseManager database) {
        this.database = database;
    }

    public void record(String kind, String oldId, String newId, String note) {
        Optional<String> existing = find(kind, oldId);
        if (existing.isPresent()) {
            if (!existing.get().equals(newId)) {
                throw new IllegalStateException("mapping conflict: " + kind + "/" + oldId
                        + " -> " + existing.get() + " vs " + newId);
            }
            return;
        }
        Jdbc.update(database,
                "INSERT INTO migration_mappings (kind, old_id, new_id, note, created_at)"
                        + " VALUES (?, ?, ?, ?, ?)",
                kind, oldId, newId, note, Jdbc.writeInstant(Instant.now()));
    }

    public Optional<String> find(String kind, String oldId) {
        return Optional.ofNullable(Jdbc.queryOne(database, resultSet -> resultSet.getString("new_id"),
                "SELECT new_id FROM migration_mappings WHERE kind = ? AND old_id = ?", kind, oldId));
    }

    public long count(String kind) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM migration_mappings WHERE kind = ?", kind);
    }
}
