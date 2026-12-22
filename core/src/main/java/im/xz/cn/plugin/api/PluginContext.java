/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.api;

import im.xz.cn.config.SystemConfig;
import im.xz.cn.database.DatabaseManager;

import java.io.File;

public interface PluginContext {

    String getName();

    String getFriendlyName();

    String getVersion();

    File getDataFolder();

    PluginLogger getLogger();

    DatabaseManager getDatabaseManager();

    SystemConfig getSystemConfig();

    File getServerDirectory();

    void registerMenu(PluginMenu menu);

    void registerApiRoute(String path, PluginApiHandler handler);

    void registerUserRoute(String method, String path, PluginApiHandler handler);

    void registerYggdrasilRoute(String method, String path, PluginApiHandler handler);
}
