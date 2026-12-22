/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture;

import java.util.Locale;


public final class UserTextureUrlResolver {

    private UserTextureUrlResolver() {
    }

    
    public static String faceUrl(String type, String hash) {
        String base = url(type, hash);
        return base == null ? null : base + "/face";
    }

    public static String url(String type, String hash) {
        if (type == null || hash == null || hash.isBlank()) {
            return null;
        }
        return "/api/v2/texture-files/" + type.toUpperCase(Locale.ROOT) + "/"
                + hash.toLowerCase(Locale.ROOT);
    }
}
