/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.admin;

import im.xz.cn.web.view.AdminPage;

public class AdminLayoutHelper {

    public static String renderAdminLayout(String currentPage, String adminUsername, String adminRole, String content) {
        return AdminPage.renderAdminLayout(currentPage, adminUsername, adminRole, content);
    }

    public static String renderAdminLayout(String currentPage, String adminUsername, String roleLabel, String content, String csrfToken) {
        return AdminPage.renderAdminLayout(currentPage, adminUsername, roleLabel, content, csrfToken);
    }

    public static String roleLabel(io.javalin.http.Context ctx) {
        if (im.xz.cn.auth.SessionManager.isAdminRoot(ctx)) return "Root";
        String group = im.xz.cn.auth.SessionManager.getAdminPermGroup(ctx);
        if (group == null || group.isBlank()) return "Root";
        String alias = im.xz.cn.i18n.AdminI18n.tOrNull("permGroup." + group);
        return alias != null ? alias : group;
    }
}
