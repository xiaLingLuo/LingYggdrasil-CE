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
import java.util.Optional;


public final class ProfileCredentialRepository {

    public record Credential(String profileId, String keyCipher, String keyDigest, int keyVersion,
                             Instant updatedAt) {
    }

    private final DatabaseManager database;

    public ProfileCredentialRepository(DatabaseManager database) {
        this.database = database;
    }

    public Optional<Credential> find(String profileId) {
        return Optional.ofNullable(Jdbc.queryOne(database,
                resultSet -> new Credential(
                        resultSet.getString("profile_id"),
                        resultSet.getString("key_cipher"),
                        resultSet.getString("key_digest"),
                        resultSet.getInt("key_version"),
                        Jdbc.readInstant(resultSet, "updated_at")),
                "SELECT profile_id, key_cipher, key_digest, key_version, updated_at"
                        + " FROM profile_credentials WHERE profile_id = ?",
                profileId));
    }

    public void upsert(String profileId, String keyCipher, String keyDigest, int keyVersion) {
        Jdbc.update(database, "DELETE FROM profile_credentials WHERE profile_id = ?", profileId);
        Jdbc.update(database,
                "INSERT INTO profile_credentials (profile_id, key_cipher, key_digest, key_version, updated_at)"
                        + " VALUES (?, ?, ?, ?, ?)",
                profileId, keyCipher, keyDigest, keyVersion, Jdbc.writeInstant(Instant.now()));
    }

    public int delete(String profileId) {
        return Jdbc.update(database, "DELETE FROM profile_credentials WHERE profile_id = ?", profileId);
    }
}
