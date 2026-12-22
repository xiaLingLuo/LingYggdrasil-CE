/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import im.xz.cn.permission.PermissionNode;

import java.nio.file.Path;
import java.util.List;

public record PluginDescriptor(
        String name,
        String version,
        String mainClass,
        String apiVer,
        boolean hotReloadable,
        String friendlyName,
        List<String> authors,
        String website,
        String description,
        String iconPath,
        List<String> depend,
        List<String> softdepend,
        List<PermissionNode> permissions,
        Path jarPath,
        String fileName
) {
    public String displayName() {
        return (friendlyName == null || friendlyName.isBlank()) ? name : friendlyName;
    }

    public String sourceName() {
        return displayName();
    }
}
