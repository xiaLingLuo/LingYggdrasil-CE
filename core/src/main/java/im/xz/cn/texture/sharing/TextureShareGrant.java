/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.sharing;

import java.time.Instant;


public record TextureShareGrant(
        long id,
        long ownerUploadId,
        String ownerId,
        String recipientId,
        long assetId,
        GrantState state,
        Instant createdAt,
        Instant endedAt
) {

    public TextureShareGrant {
        if (ownerId == null || ownerId.isBlank() || recipientId == null || recipientId.isBlank()) {
            throw new IllegalArgumentException("ownerId and recipientId are required");
        }
        if (ownerId.equals(recipientId)) {
            throw new IllegalArgumentException("cannot share with yourself");
        }
        if (assetId <= 0 || ownerUploadId <= 0) {
            throw new IllegalArgumentException("ownerUploadId and assetId are required");
        }
        if (state == null) {
            throw new IllegalArgumentException("state is required");
        }
    }

    public boolean active() {
        return state.active();
    }
}
