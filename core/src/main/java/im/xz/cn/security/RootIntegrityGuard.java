/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.security;

import im.xz.cn.database.DatabaseManager;

public final class RootIntegrityGuard {
    public static final String MESSAGE =
            "数据库核心遭到篡改！为确保安全，目前已关闭35599端口的任何功能！请立即检查系统安全！";

    private RootIntegrityGuard() {}

    public static boolean isValid(DatabaseManager db) {
        try {
            var row = db.executeQuerySingle("SELECT COUNT(*) AS cnt FROM root_info");
            if (row == null || row.get("cnt") == null) return false;
            return ((Number) row.get("cnt")).longValue() == 1L;
        } catch (Exception e) {
            return false;
        }
    }
}
