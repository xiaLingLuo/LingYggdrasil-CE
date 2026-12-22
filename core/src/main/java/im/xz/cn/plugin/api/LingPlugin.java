/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.api;

public abstract class LingPlugin {

    private PluginContext context;

    public final void bind(PluginContext context) {
        this.context = context;
    }

    protected final PluginContext context() {
        return context;
    }

    public void onLoad(PluginContext context) {}

    public void onEnable() {}

    public void onDisable() {}
}
