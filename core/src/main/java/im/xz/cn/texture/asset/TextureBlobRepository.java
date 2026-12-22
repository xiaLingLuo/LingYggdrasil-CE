/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.asset;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.time.Instant;
import java.util.Optional;


public final class TextureBlobRepository {

    private static final Jdbc.RowMapper<TextureBlob> MAPPER = resultSet -> new TextureBlob(
            resultSet.getLong("id"),
            resultSet.getString("sha256"),
            resultSet.getLong("size_bytes"),
            resultSet.getString("content_type"),
            resultSet.getString("storage_key"),
            BlobState.parse(resultSet.getString("state")),
            Jdbc.readInstant(resultSet, "created_at")
    );

    private final DatabaseManager database;

    public TextureBlobRepository(DatabaseManager database) {
        this.database = database;
    }

    public Optional<TextureBlob> findById(long id) {
        return Optional.ofNullable(Jdbc.queryOne(database, MAPPER,
                "SELECT * FROM texture_blobs WHERE id = ?", id));
    }

    public Optional<TextureBlob> findBySha256(String sha256) {
        return Optional.ofNullable(Jdbc.queryOne(database, MAPPER,
                "SELECT * FROM texture_blobs WHERE sha256 = ?", sha256));
    }

    public long insert(TextureBlob blob) {
        long id = Jdbc.insert(database,
                "INSERT INTO texture_blobs (sha256, size_bytes, content_type, storage_key, state, created_at)"
                        + " VALUES (?, ?, ?, ?, ?, ?)",
                blob.sha256(), blob.sizeBytes(), blob.contentType(), blob.storageKey(),
                blob.state().name(), Jdbc.writeInstant(blob.createdAt()));
        return id;
    }

    public int updateState(long id, BlobState state) {
        return Jdbc.update(database, "UPDATE texture_blobs SET state = ? WHERE id = ?",
                state.name(), id);
    }

    
    public long totalSizeBytes() {
        return Jdbc.queryCount(database, "SELECT COALESCE(SUM(size_bytes), 0) FROM texture_blobs"
                + " WHERE state <> 'DELETED'");
    }

    public long countReady() {
        return Jdbc.queryCount(database, "SELECT COUNT(*) FROM texture_blobs WHERE state = 'READY'");
    }

    
    public int deleteIfUnreferenced(long id, Instant now) {
        long references = Jdbc.queryCount(database, "SELECT COUNT(*) FROM texture_assets WHERE blob_id = ?", id);
        if (references > 0) {
            return 0;
        }
        return Jdbc.update(database, "DELETE FROM texture_blobs WHERE id = ?", id);
    }
}
