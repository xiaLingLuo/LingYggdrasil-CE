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
import im.xz.cn.model.PermGroup;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PermGroupDao {
    private static final logApi log = logApi.getLogger(PermGroupDao.class);
    private final DatabaseManager db;

    public PermGroupDao(DatabaseManager db) {
        this.db = db;
    }

    public void insert(PermGroup g) {
        db.executeUpdate(
            "INSERT INTO op_perm_group (id, name, permissions, created_at) VALUES (?, ?, ?, ?)",
            g.getId(), g.getName(), g.getPermissions(), g.getCreatedAt());
    }

    public PermGroup findById(String id) {
        return querySingle("SELECT * FROM op_perm_group WHERE id = ?", id);
    }

    public PermGroup findByName(String name) {
        return querySingle("SELECT * FROM op_perm_group WHERE name = ?", name);
    }

    public List<PermGroup> findAll() {
        List<PermGroup> list = new ArrayList<>();
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM op_perm_group ORDER BY created_at ASC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(PermGroup.fromResultSet(rs));
            }
        } catch (SQLException e) {
            log.error("PermGroupDao.findAll failed: {}", e.getMessage(), e);
            throw new RuntimeException("PermGroupDao.findAll failed", e);
        }
        return list;
    }

    public void updatePermissions(String id, String permissions) {
        db.executeUpdate("UPDATE op_perm_group SET permissions = ? WHERE id = ?", permissions, id);
    }

    public void updateName(String id, String name) {
        db.executeUpdate("UPDATE op_perm_group SET name = ? WHERE id = ?", name, id);
    }

    public void delete(String id) {
        db.executeUpdate("DELETE FROM op_perm_group WHERE id = ?", id);
    }

    public int count() {
        var row = db.executeQuerySingle("SELECT COUNT(*) AS cnt FROM op_perm_group");
        if (row != null && row.get("cnt") != null) {
            return ((Number) row.get("cnt")).intValue();
        }
        return 0;
    }

    public int countAdminsUsing(String groupName) {
        var row = db.executeQuerySingle("SELECT COUNT(*) AS cnt FROM admins WHERE perm_group = ?", groupName);
        if (row != null && row.get("cnt") != null) {
            return ((Number) row.get("cnt")).intValue();
        }
        return 0;
    }

    private PermGroup querySingle(String sql, Object... params) {
        try (Connection conn = db.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return PermGroup.fromResultSet(rs);
                }
            }
        } catch (SQLException e) {
            log.error("PermGroupDao query failed: {}", e.getMessage(), e);
            throw new RuntimeException("PermGroupDao query failed", e);
        }
        return null;
    }
}
