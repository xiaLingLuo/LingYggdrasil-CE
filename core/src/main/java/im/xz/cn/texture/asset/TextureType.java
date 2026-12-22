/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.asset;

import java.util.Locale;


public enum TextureType {
    SKIN,
    CAPE;

    public static TextureType parse(String raw) {
        if (raw == null || raw.isBlank()) {
            throw new IllegalArgumentException("texture type is required");
        }
        return switch (raw.trim().toUpperCase(Locale.ROOT)) {
            case "SKIN" -> SKIN;
            case "CAPE" -> CAPE;
            default -> throw new IllegalArgumentException("unknown texture type: " + raw);
        };
    }
}
