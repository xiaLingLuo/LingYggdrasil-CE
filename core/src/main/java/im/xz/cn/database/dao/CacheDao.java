/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.database.dao;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.common.TimeUtil;

public class CacheDao {
    private final DatabaseManager db;

    public CacheDao(DatabaseManager db) {
        this.db = db;
    }

    public void put(String key, String value, String type, int ttlSeconds) {
        String now = TimeUtil.now();
        String expiresAt = TimeUtil.plusSeconds(ttlSeconds);

        String dbType = db.getDbType();
        if ("mysql".equalsIgnoreCase(dbType)) {
            db.executeUpdate(
                "INSERT INTO cache_store (cache_key, cache_value, cache_type, created_at, expires_at) VALUES (?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE cache_value = VALUES(cache_value), cache_type = VALUES(cache_type), created_at = VALUES(created_at), expires_at = VALUES(expires_at)",
                key, value, type, now, expiresAt
            );
        } else if ("pgsql".equalsIgnoreCase(dbType)) {
            db.executeUpdate(
                "INSERT INTO cache_store (cache_key, cache_value, cache_type, created_at, expires_at) VALUES (?, ?, ?, ?, ?) " +
                "ON CONFLICT (cache_key) DO UPDATE SET cache_value = EXCLUDED.cache_value, cache_type = EXCLUDED.cache_type, created_at = EXCLUDED.created_at, expires_at = EXCLUDED.expires_at",
                key, value, type, now, expiresAt
            );
        } else {
            db.executeUpdate(
                "INSERT OR REPLACE INTO cache_store (cache_key, cache_value, cache_type, created_at, expires_at) VALUES (?, ?, ?, ?, ?)",
                key, value, type, now, expiresAt
            );
        }
    }

    public boolean putIfAbsent(String key, String value, String type, int ttlSeconds) {
        String now = TimeUtil.now();
        String expiresAt = TimeUtil.plusSeconds(ttlSeconds);

        String dbType = db.getDbType();
        int affected;
        if ("mysql".equalsIgnoreCase(dbType)) {
            affected = db.executeUpdate(
                "INSERT IGNORE INTO cache_store (cache_key, cache_value, cache_type, created_at, expires_at) VALUES (?, ?, ?, ?, ?)",
                key, value, type, now, expiresAt
            );
        } else if ("pgsql".equalsIgnoreCase(dbType)) {
            affected = db.executeUpdate(
                "INSERT INTO cache_store (cache_key, cache_value, cache_type, created_at, expires_at) VALUES (?, ?, ?, ?, ?) " +
                "ON CONFLICT (cache_key) DO NOTHING",
                key, value, type, now, expiresAt
            );
        } else {
            affected = db.executeUpdate(
                "INSERT OR IGNORE INTO cache_store (cache_key, cache_value, cache_type, created_at, expires_at) VALUES (?, ?, ?, ?, ?)",
                key, value, type, now, expiresAt
            );
        }
        if (affected == 0) {
            affected = db.executeUpdate(
                "UPDATE cache_store SET cache_value = ?, cache_type = ?, created_at = ?, expires_at = ? " +
                "WHERE cache_key = ? AND expires_at <= ?",
                value, type, now, expiresAt, key, now
            );
        }
        return affected > 0;
    }

    public String get(String key) {
        String now = TimeUtil.now();
        var result = db.executeQuerySingle(
            "SELECT cache_value FROM cache_store WHERE cache_key = ? AND expires_at > ?",
            key, now
        );
        if (result != null && result.get("cache_value") != null) {
            return String.valueOf(result.get("cache_value"));
        }
        return null;
    }

    public void delete(String key) {
        db.executeUpdate("DELETE FROM cache_store WHERE cache_key = ?", key);
    }

    public void deleteByType(String type) {
        db.executeUpdate("DELETE FROM cache_store WHERE cache_type = ?", type);
    }

    public void cleanExpired() {
        String now = TimeUtil.now();
        db.executeUpdate("DELETE FROM cache_store WHERE expires_at < ?", now);
    }

    public boolean exists(String key) {
        String now = TimeUtil.now();
        var result = db.executeQuerySingle(
            "SELECT COUNT(*) AS cnt FROM cache_store WHERE cache_key = ? AND expires_at > ?",
            key, now
        );
        if (result != null && result.get("cnt") != null) {
            return ((Number) result.get("cnt")).intValue() > 0;
        }
        return false;
    }

    public int incrementAndGet(String key, String type, int ttlSeconds) {
        return incrementAndGet(key, type, ttlSeconds, false);
    }

    public int incrementAndGet(String key, String type, int ttlSeconds, boolean refreshTtl) {
        String now = TimeUtil.now();
        String expiresAt = TimeUtil.plusSeconds(ttlSeconds);
        String castType = "mysql".equalsIgnoreCase(db.getDbType()) ? "SIGNED" : "INTEGER";
        int affected = incrementExisting(key, now, expiresAt, castType, refreshTtl);
        if (affected == 0) {
            if (putIfAbsent(key, "1", type, ttlSeconds)) return 1;
            incrementExisting(key, now, expiresAt, castType, refreshTtl);
        }
        String val = get(key);
        try {
            return (val != null) ? Integer.parseInt(val) : 1;
        } catch (NumberFormatException e) {
            return 1;
        }
    }

    private int incrementExisting(String key, String now, String expiresAt, String castType, boolean refreshTtl) {
        if (refreshTtl) {
            return db.executeUpdate(
                    "UPDATE cache_store SET cache_value = CAST(cache_value AS " + castType + ") + 1, created_at = ?, expires_at = ? " +
                    "WHERE cache_key = ? AND expires_at > ?",
                    now, expiresAt, key, now);
        }
        return db.executeUpdate(
                "UPDATE cache_store SET cache_value = CAST(cache_value AS " + castType + ") + 1 " +
                "WHERE cache_key = ? AND expires_at > ?",
                key, now);
    }
}
