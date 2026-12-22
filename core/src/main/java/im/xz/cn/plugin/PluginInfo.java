/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import java.util.List;

public record PluginInfo(
        String name,
        String displayName,
        String version,
        String apiVer,
        List<String> authors,
        String website,
        String description,
        boolean hotReloadable,
        String state,
        String error,
        List<String> missingDependencies,
        boolean hasIcon,
        boolean hasMenu
) {}
