/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import im.xz.cn.logging.DailyFileWriter;
import im.xz.cn.logging.LogFormat;
import im.xz.cn.plugin.api.PluginLogger;

import java.io.File;

final class PluginLoggerImpl implements PluginLogger {

    private final String source;
    private final DailyFileWriter writer;

    PluginLoggerImpl(String pluginName, File dataFolder) {
        this.source = pluginName;
        this.writer = new DailyFileWriter(new File(dataFolder, "logs"), pluginName,
                im.xz.cn.logging.ServiceLog.pluginRetentionDays());
    }

    void close() {
        writer.close();
    }

    @Override
    public void debug(String message, Object... arguments) {
        writer.write("DEBUG", source, LogFormat.format(message, arguments));
    }

    @Override
    public void info(String message, Object... arguments) {
        writer.write("INFO", source, LogFormat.format(message, arguments));
    }

    @Override
    public void warn(String message, Object... arguments) {
        writer.write("WARN", source, LogFormat.format(message, arguments));
    }

    @Override
    public void error(String message, Object... arguments) {
        writer.write("ERROR", source, LogFormat.format(message, arguments));
    }
}
