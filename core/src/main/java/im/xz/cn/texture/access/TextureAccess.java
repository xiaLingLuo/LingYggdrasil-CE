/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.access;

import java.util.Set;


public record TextureAccess(boolean canUse, boolean publicationAvailable, Set<AccessSource> sources) {

    public TextureAccess {
        sources = sources == null ? Set.of() : Set.copyOf(sources);
    }

    public static TextureAccess denied(boolean publicationAvailable) {
        return new TextureAccess(false, publicationAvailable, Set.of());
    }

    public boolean via(AccessSource source) {
        return sources.contains(source);
    }
}
