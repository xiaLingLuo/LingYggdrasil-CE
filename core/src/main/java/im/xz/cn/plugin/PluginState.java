/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

public enum PluginState {
    ENABLED("enabled"),
    DISABLED("disabled"),
    MISSING_DEPENDENCY("missingDependency"),
    LOAD_FAILED("loadFailed"),
    INCOMPATIBLE("incompatible");

    private final String key;

    PluginState(String key) {
        this.key = key;
    }

    public String key() {
        return key;
    }
}
