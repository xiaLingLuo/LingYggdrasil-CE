/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.asset;

import java.time.Instant;


public record TextureAsset(
        long id,
        long blobId,
        TextureType type,
        int width,
        int height,
        String adminFileName,
        String authorName,
        AssetState state,
        Instant createdAt
) {

    public TextureAsset {
        if (blobId <= 0) {
            throw new IllegalArgumentException("blobId is required");
        }
        if (type == null) {
            throw new IllegalArgumentException("type is required");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("asset dimensions must be positive");
        }
        if (state == null) {
            throw new IllegalArgumentException("state is required");
        }
    }

    
    public String authorDisplayName() {
        return authorName == null || authorName.isBlank() ? "佚名" : authorName;
    }

    
    public enum AssetState {
        READY,
        REMOVED;

        public static AssetState parse(String raw) {
            return valueOf(raw.trim().toUpperCase(java.util.Locale.ROOT));
        }
    }
}
