/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.spi;

import java.util.List;
import java.util.regex.Pattern;


public record PluginDescriptor(
        String id,
        String name,
        String version,
        String mainClass,
        String apiVersion,
        String author,
        String description,
        List<String> dependencies,
        List<String> permissions
) {

    private static final Pattern ID_PATTERN = Pattern.compile("[a-z][a-z0-9_-]{1,63}");
    private static final Pattern VERSION_PATTERN = Pattern.compile("\\d+(\\.\\d+){0,3}([-+][0-9A-Za-z.-]+)?");

    public PluginDescriptor {
        if (id == null || !ID_PATTERN.matcher(id).matches()) {
            throw new IllegalArgumentException("invalid plugin id: " + id);
        }
        if (mainClass == null || mainClass.isBlank()) {
            throw new IllegalArgumentException("plugin mainClass is required");
        }
        if (version == null || !VERSION_PATTERN.matcher(version).matches()) {
            throw new IllegalArgumentException("invalid plugin version: " + version);
        }
        if (apiVersion == null || !VERSION_PATTERN.matcher(apiVersion).matches()) {
            throw new IllegalArgumentException("invalid plugin apiVersion: " + apiVersion);
        }
        dependencies = dependencies == null ? List.of() : List.copyOf(dependencies);
        permissions = permissions == null ? List.of() : List.copyOf(permissions);
        name = name == null || name.isBlank() ? id : name;
    }
}
