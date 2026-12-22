/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.admin;

import im.xz.cn.auth.SessionManager;
import im.xz.cn.database.dao.AdminDao;
import im.xz.cn.database.dao.ProfileDao;
import im.xz.cn.database.dao.TokenDao;
import im.xz.cn.database.dao.UserDao;
import im.xz.cn.web.view.AdminPage;

import io.javalin.http.Context;

import java.util.LinkedHashMap;
import java.util.Map;

public class AdminDashboardHandler {
    private final UserDao userDao;
    private final ProfileDao profileDao;
    private final TokenDao tokenDao;
    private final AdminDao adminDao;

    public AdminDashboardHandler(UserDao userDao, ProfileDao profileDao, TokenDao tokenDao, AdminDao adminDao) {
        this.userDao = userDao;
        this.profileDao = profileDao;
        this.tokenDao = tokenDao;
        this.adminDao = adminDao;
    }

    public void dashboardPage(Context ctx) {
        String adminUsername = ctx.sessionAttribute("adminUsername");
        String adminRole = AdminLayoutHelper.roleLabel(ctx);
        String csrfToken = SessionManager.getOrCreateCsrfToken(ctx);

        ctx.html(AdminPage.renderDashboardPage(adminUsername, adminRole, csrfToken));
    }

    public void getStats(Context ctx) {
        if (!im.xz.cn.security.AdminPermissions.require(ctx, "admin.dashboard.view")) return;
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("userCount", userDao.count());
        stats.put("profileCount", profileDao.count());
        stats.put("activeTokenCount", tokenDao.countActive());
        stats.put("adminCount", adminDao.count());
        ctx.json(stats);
    }


}
