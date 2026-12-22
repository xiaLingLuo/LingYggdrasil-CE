/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.publication;

import im.xz.cn.texture.asset.TextureType;

import java.time.Instant;


public record PublicTextureSummary(
        long publicationId,
        long assetId,
        TextureType type,
        String hash,
        String displayName,
        String authorName,
        long likes,
        long favorites,
        Instant firstPublishedAt,
        Instant lastPublishedAt
) {

    public long heat() {
        return likes + favorites * 5L;
    }
}
