/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.asset;

import java.time.Instant;


public record TextureBlob(
        long id,
        String sha256,
        long sizeBytes,
        String contentType,
        String storageKey,
        BlobState state,
        Instant createdAt
) {

    public TextureBlob {
        if (sha256 == null || sha256.length() != 64) {
            throw new IllegalArgumentException("sha256 must be 64 hex characters");
        }
        if (sizeBytes < 0) {
            throw new IllegalArgumentException("sizeBytes must be >= 0");
        }
        if (contentType == null || contentType.isBlank()) {
            throw new IllegalArgumentException("contentType is required");
        }
        if (storageKey == null || storageKey.isBlank()) {
            throw new IllegalArgumentException("storageKey is required");
        }
        if (state == null) {
            throw new IllegalArgumentException("state is required");
        }
    }

    public static TextureBlob newBlob(String sha256, long sizeBytes, String contentType,
                                      String storageKey, Instant createdAt) {
        return new TextureBlob(0L, sha256, sizeBytes, contentType, storageKey, BlobState.STAGING, createdAt);
    }
}
