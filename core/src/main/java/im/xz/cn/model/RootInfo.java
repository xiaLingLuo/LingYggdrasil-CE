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

public class RootInfo {
    private String id;
    private String username;
    private String email;
    private String passwordHash;
    private String createdAt;
    private String lastLogin;
    private String theme = "light";
    private String language = im.xz.cn.i18n.LocaleResolver.defaultLocale();

    public RootInfo() {}

    public RootInfo(String id, String username, String email, String passwordHash, String createdAt) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.passwordHash = passwordHash;
        this.createdAt = createdAt;
    }

    public static RootInfo fromResultSet(ResultSet rs) throws SQLException {
        RootInfo r = new RootInfo(
                rs.getString("id"), rs.getString("username"), rs.getString("email"),
                rs.getString("password_hash"), rs.getString("created_at"));
        try { r.setLastLogin(rs.getString("last_login")); } catch (SQLException ignored) {}
        try {
            String theme = rs.getString("theme");
            if (theme != null && !theme.isBlank()) r.setTheme(theme);
        } catch (SQLException ignored) {}
        try {
            String language = rs.getString("language");
            if (language != null && !language.isBlank()) r.setLanguage(language);
        } catch (SQLException ignored) {}
        return r;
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
}
