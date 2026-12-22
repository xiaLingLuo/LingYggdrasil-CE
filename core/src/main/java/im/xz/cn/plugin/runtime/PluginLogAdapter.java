/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.runtime;

import im.xz.cn.logging.logApi;
import im.xz.cn.plugin.spi.PluginLogger;


public final class PluginLogAdapter implements PluginLogger {

    private final logApi logger;

    public PluginLogAdapter(String pluginId) {
        this.logger = logApi.getLogger(PluginLogAdapter.class);
        this.pluginId = pluginId;
    }

    private final String pluginId;

    @Override
    public void info(String message, Object... args) {
        logger.info("[Plugin:" + pluginId + "] " + message, args);
    }

    @Override
    public void warn(String message, Object... args) {
        logger.warn("[Plugin:" + pluginId + "] " + message, args);
    }

    @Override
    public void error(String message, Object... args) {
        logger.error("[Plugin:" + pluginId + "] " + message, args);
    }

    @Override
    public void error(String message, Throwable cause, Object... args) {
        logger.error("[Plugin:" + pluginId + "] " + message, cause, args);
    }
}
