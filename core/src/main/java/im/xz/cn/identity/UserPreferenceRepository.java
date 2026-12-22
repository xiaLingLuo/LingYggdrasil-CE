/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.identity;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.time.Instant;


public final class UserPreferenceRepository {

    private final DatabaseManager database;

    public UserPreferenceRepository(DatabaseManager database) {
        this.database = database;
    }

    public boolean isAccountPasswordLoginAllowed(String userId) {
        if (userId == null || userId.isBlank()) {
            return false;
        }
        Boolean allowed = Jdbc.queryOne(database,
                resultSet -> resultSet.getBoolean("allow_account_password_login"),
                "SELECT allow_account_password_login FROM user_preferences WHERE user_id = ?", userId);
        return allowed == null || allowed;
    }

    public void setAccountPasswordLoginAllowed(String userId, boolean allowed) {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId is required");
        }
        String now = Jdbc.writeInstant(Instant.now());
        long existing = Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM user_preferences WHERE user_id = ?", userId);
        if (existing > 0) {
            Jdbc.update(database,
                    "UPDATE user_preferences SET allow_account_password_login = ?, updated_at = ?"
                            + " WHERE user_id = ?", allowed, now, userId);
        } else {
            Jdbc.update(database,
                    "INSERT INTO user_preferences (user_id, allow_account_password_login, updated_at)"
                            + " VALUES (?, ?, ?)", userId, allowed, now);
        }
    }

    
    public long countRows() {
        return Jdbc.queryCount(database, "SELECT COUNT(*) FROM user_preferences");
    }
}
