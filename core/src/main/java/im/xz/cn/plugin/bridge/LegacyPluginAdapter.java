/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.bridge;

import im.xz.cn.config.SystemConfig;
import im.xz.cn.database.DatabaseManager;
import im.xz.cn.plugin.api.LingPlugin;
import im.xz.cn.plugin.spi.Plugin;
import im.xz.cn.plugin.spi.PluginContext;

import java.io.File;


public final class LegacyPluginAdapter implements Plugin {

    private final LingPlugin legacy;
    private final DatabaseManager database;
    private final SystemConfig systemConfig;
    private final File serverDirectory;
    private volatile PluginContext context;

    public LegacyPluginAdapter(LingPlugin legacy,
                               DatabaseManager database,
                               SystemConfig systemConfig,
                               File serverDirectory) {
        if (legacy == null) {
            throw new IllegalArgumentException("legacy plugin is required");
        }
        this.legacy = legacy;
        this.database = database;
        this.systemConfig = systemConfig;
        this.serverDirectory = serverDirectory;
    }

    @Override
    public void onLoad(PluginContext context) {
        this.context = context;
        LegacyPluginContextAdapter legacyContext =
                new LegacyPluginContextAdapter(context, database, systemConfig, serverDirectory);
        legacy.bind(legacyContext);
        legacy.onLoad(legacyContext);
    }

    @Override
    public void onEnable() {
        legacy.onEnable();
    }

    @Override
    public void onDisable() {
        legacy.onDisable();
    }

    public LingPlugin legacyPlugin() {
        return legacy;
    }
}
