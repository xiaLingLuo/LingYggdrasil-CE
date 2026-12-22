/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.library;


public enum UploadState {
    ACTIVE,
    REVOKED;

    public static UploadState parse(String raw) {
        return valueOf(raw.trim().toUpperCase(java.util.Locale.ROOT));
    }
}
