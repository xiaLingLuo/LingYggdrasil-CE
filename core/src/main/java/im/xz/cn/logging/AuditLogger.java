/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.logging;

public class AuditLogger {

    private AuditLogger() {
    }

    public static void logLogin(String user, String ip, boolean success) {
        if (success) {
            write("INFO", "LOGIN_SUCCESS user=" + user + " ip=" + ip);
        } else {
            write("WARN", "LOGIN_FAILURE user=" + user + " ip=" + ip);
        }
    }

    public static void logLogout(String user, String ip) {
        write("INFO", "LOGOUT user=" + user + " ip=" + ip);
    }

    public static void logPasswordChange(String user, String ip) {
        write("INFO", "PASSWORD_CHANGE user=" + user + " ip=" + ip);
    }

    public static void logPermissionChange(String admin, String target, String action, String ip) {
        write("INFO", "PERMISSION_CHANGE admin=" + admin + " target=" + target + " action=" + action + " ip=" + ip);
    }

    public static void logSensitiveOperation(String user, String action, String ip) {
        write("INFO", "SENSITIVE_OPERATION user=" + user + " action=" + action + " ip=" + ip);
    }

    private static void write(String level, String message) {
        ServiceLog.write(ServiceLog.AUDIT, level, "AuditLogger", message);
    }
}
