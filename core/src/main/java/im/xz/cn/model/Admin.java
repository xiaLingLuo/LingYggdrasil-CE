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

public class Admin {
    private String id;
    private String username;
    private String email;
    private String passwordHash;
    private String createdAt;
    private String lastLogin;
    private String theme = "light";
    private String language = im.xz.cn.i18n.LocaleResolver.defaultLocale();
    private String permGroup = "op";

    public Admin(String id, String username, String email, String passwordHash, String createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
    }

    public static Admin fromResultSet(ResultSet rs) throws SQLException {
        String id = rs.getString("id");
        String username = rs.getString("username");
        String email = rs.getString("email");
        String passwordHash = rs.getString("password_hash");
        String createdAt = rs.getString("created_at");
        Admin admin = new Admin(id, username, email, passwordHash, createdAt);
        try {
            admin.setLastLogin(rs.getString("last_login"));
        } catch (SQLException ignored) {}
        try {
            String theme = rs.getString("theme");
            if (theme != null && !theme.isBlank()) admin.setTheme(theme);
        } catch (SQLException ignored) {}
        try {
            String language = rs.getString("language");
            if (language != null && !language.isBlank()) admin.setLanguage(language);
        } catch (SQLException ignored) {}
        try {
            String permGroup = rs.getString("perm_group");
            if (permGroup != null && !permGroup.isBlank()) admin.setPermGroup(permGroup);
        } catch (SQLException ignored) {}
        return admin;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getLastLogin() { return lastLogin; }
    public void setLastLogin(String lastLogin) { this.lastLogin = lastLogin; }

    public String getTheme() { return theme; }
    public void setTheme(String theme) { this.theme = theme; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getPermGroup() { return permGroup; }
    public void setPermGroup(String permGroup) { this.permGroup = permGroup; }
}
