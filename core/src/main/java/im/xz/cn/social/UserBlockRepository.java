/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.social;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.time.Instant;
import java.util.List;


public final class UserBlockRepository {

    private final DatabaseManager database;

    public UserBlockRepository(DatabaseManager database) {
        this.database = database;
    }

    public void block(String blockerId, String blockedId, Instant now) {
        if (blockerId == null || blockedId == null || blockerId.isBlank() || blockedId.isBlank()) {
            throw new IllegalArgumentException("both users are required");
        }
        if (blockerId.equals(blockedId)) {
            throw new IllegalArgumentException("cannot block yourself");
        }
        if (isBlocked(blockerId, blockedId)) {
            return;
        }
        Jdbc.update(database,
                "INSERT INTO user_blocks (blocker_id, blocked_id, created_at) VALUES (?, ?, ?)",
                blockerId, blockedId, now.toString());
    }

    public boolean unblock(String blockerId, String blockedId) {
        return Jdbc.update(database,
                "DELETE FROM user_blocks WHERE blocker_id = ? AND blocked_id = ?",
                blockerId, blockedId) > 0;
    }

    public boolean isBlocked(String blockerId, String blockedId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM user_blocks WHERE blocker_id = ? AND blocked_id = ?",
                blockerId, blockedId) > 0;
    }

    public List<String> blockedBy(String blockerId) {
        return Jdbc.queryMany(database, resultSet -> resultSet.getString("blocked_id"),
                "SELECT blocked_id FROM user_blocks WHERE blocker_id = ? ORDER BY created_at",
                blockerId);
    }

    public int deleteAll(String blockerId) {
        return Jdbc.update(database, "DELETE FROM user_blocks WHERE blocker_id = ?", blockerId);
    }

    public long countBy(String blockerId) {
        return Jdbc.queryCount(database,
                "SELECT COUNT(*) FROM user_blocks WHERE blocker_id = ?", blockerId);
    }
}
