/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.publication;

import java.time.Instant;


public record TexturePublication(
        long id,
        String publisherId,
        long assetId,
        PublicationState state,
        Instant firstPublishedAt,
        Instant lastPublishedAt,
        Instant withdrawnAt,
        long version
) {

    public TexturePublication {
        if (publisherId == null || publisherId.isBlank()) {
            throw new IllegalArgumentException("publisherId is required");
        }
        if (assetId <= 0) {
            throw new IllegalArgumentException("assetId is required");
        }
        if (state == null) {
            throw new IllegalArgumentException("state is required");
        }
    }

    public boolean available() {
        return state.available();
    }

    public TexturePublication withState(PublicationState newState, Instant now, long newVersion) {
        Instant withdrawn = newState == PublicationState.PUBLIC ? null
                : (withdrawnAt != null ? withdrawnAt : now);
        Instant lastPublished = newState == PublicationState.PUBLIC ? now : lastPublishedAt;
        return new TexturePublication(id, publisherId, assetId, newState,
                firstPublishedAt, lastPublished, withdrawn, newVersion);
    }
}
