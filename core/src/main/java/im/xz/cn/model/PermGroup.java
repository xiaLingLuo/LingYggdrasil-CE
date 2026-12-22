/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.model;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PermGroup {
    private String id;
    private String name;
    private String permissions;
    private String createdAt;

    public PermGroup() {}

    public PermGroup(String id, String name, String permissions, String createdAt) {
        this.id = id;
        this.name = name;
        this.permissions = permissions;
        this.createdAt = createdAt;
    }

    public static PermGroup fromResultSet(ResultSet rs) throws SQLException {
        return new PermGroup(
                rs.getString("id"), rs.getString("name"),
                rs.getString("permissions"), rs.getString("created_at"));
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPermissions() { return permissions; }
    public void setPermissions(String permissions) { this.permissions = permissions; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
