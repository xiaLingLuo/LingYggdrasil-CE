/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.sharing;


public enum GrantState {
    ACTIVE,
    OWNER_REVOKED,
    RECEIVER_REMOVED;

    public static GrantState parse(String raw) {
        return valueOf(raw.trim().toUpperCase(java.util.Locale.ROOT));
    }

    public boolean active() {
        return this == ACTIVE;
    }
}
