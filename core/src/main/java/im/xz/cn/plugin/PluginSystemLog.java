/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import im.xz.cn.logging.LogFormat;
import im.xz.cn.logging.ServiceLog;

public final class PluginSystemLog {
    private static final PluginSystemLog INSTANCE = new PluginSystemLog();

    private PluginSystemLog() {}

    public static PluginSystemLog get() {
        return INSTANCE;
    }

    public void debug(String message, Object... arguments) {
        ServiceLog.write(ServiceLog.PLUGIN, "DEBUG", "PluginSystem", LogFormat.format(message, arguments));
    }

    public void info(String message, Object... arguments) {
        ServiceLog.write(ServiceLog.PLUGIN, "INFO", "PluginSystem", LogFormat.format(message, arguments));
    }

    public void warn(String message, Object... arguments) {
        ServiceLog.write(ServiceLog.PLUGIN, "WARN", "PluginSystem", LogFormat.format(message, arguments));
    }

    public void error(String message, Object... arguments) {
        ServiceLog.write(ServiceLog.PLUGIN, "ERROR", "PluginSystem", LogFormat.format(message, arguments));
    }
}
