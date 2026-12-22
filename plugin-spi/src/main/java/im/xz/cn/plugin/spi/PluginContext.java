/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.spi;

import java.nio.file.Path;


public interface PluginContext {

    String pluginId();

    Path dataDirectory();

    PluginLogger logger();

    PluginStorage storage();

    PluginScheduler scheduler();

    
    PluginRoutes routes();

    
    PluginMenus menus();

    
    PluginPermissions permissions();
}

