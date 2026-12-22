/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import im.xz.cn.plugin.api.LingPlugin;
import im.xz.cn.plugin.api.PluginApiHandler;
import im.xz.cn.plugin.api.PluginMenu;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

final class PluginHolder {
    final PluginDescriptor descriptor;
    volatile PluginState state = PluginState.DISABLED;
    volatile boolean desiredEnabled = true;
    volatile LingPlugin instance;
    volatile PluginClassLoader classLoader;
    volatile PluginLoggerImpl pluginLogger;
    volatile PluginMenu menu;
    volatile String error;
    volatile List<String> missingDependencies = List.of();
    volatile PluginIconProvider.IconData icon;
    volatile boolean iconResolved;
    final Map<String, PluginApiHandler> routes = new ConcurrentHashMap<>();

    PluginHolder(PluginDescriptor descriptor) {
        this.descriptor = descriptor;
    }

    String name() {
        return descriptor.name();
    }

    PluginDescriptor descriptor() {
        return descriptor;
    }
}
