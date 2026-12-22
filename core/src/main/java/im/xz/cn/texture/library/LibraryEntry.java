/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.library;

import java.time.Instant;


public record LibraryEntry(
        long id,
        String userId,
        long assetId,
        String alias,
        boolean hidden,
        Instant createdAt
) {

    public LibraryEntry {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId is required");
        }
        if (assetId <= 0) {
            throw new IllegalArgumentException("assetId is required");
        }
    }
}
