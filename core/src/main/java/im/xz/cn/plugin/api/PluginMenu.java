/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.api;

public record PluginMenu(String id, String title, PluginMenuRenderer renderer) {

    public PluginMenu {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("menu id must not be blank");
        if (!id.matches("[A-Za-z0-9_-]+")) throw new IllegalArgumentException("invalid menu id: " + id);
        if (title == null || title.isBlank()) title = id;
        if (renderer == null) throw new IllegalArgumentException("menu renderer must not be null");
    }
}
