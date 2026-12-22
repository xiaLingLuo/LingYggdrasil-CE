/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.permission;

public record PermissionNode(
        String key,
        PermissionType type,
        String category,
        String source,
        String description,
        boolean highRisk
) {
    public PermissionNode {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("permission key must not be blank");
        }
        if (type == null) type = PermissionType.ADMIN;
        if (source == null || source.isBlank()) source = "Unknown";
    }

    public static PermissionNode admin(String key, String category) {
        return new PermissionNode(key, PermissionType.ADMIN, category, "LingYggdrasil", null, false);
    }

    public static PermissionNode admin(String key, String category, boolean highRisk) {
        return new PermissionNode(key, PermissionType.ADMIN, category, "LingYggdrasil", null, highRisk);
    }

    public static PermissionNode user(String key, String category) {
        return new PermissionNode(key, PermissionType.USER, category, "LingYggdrasil", null, false);
    }
}
