/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.social;


public record SocialIdentity(
        String userId,
        String userCode,
        String displayName,
        String avatarUrl,
        boolean canBeFollowed,
        boolean cancelled
) {

    public SocialIdentity {
        if (userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId is required");
        }
        if (displayName == null) {
            displayName = "";
        }
        if (avatarUrl == null || avatarUrl.isBlank()) {
            avatarUrl = SocialIdentityService.DEFAULT_AVATAR;
        }
    }
}
