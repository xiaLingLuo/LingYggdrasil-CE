/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.identity;

import java.util.Objects;


public record Actor(ActorType type, String id) {

    public Actor {
        Objects.requireNonNull(type, "type");
        if ((type == ActorType.USER || type == ActorType.ADMIN || type == ActorType.PROFILE)
                && (id == null || id.isBlank())) {
            throw new IllegalArgumentException(type + " actor requires a non-blank id");
        }
    }

    public static Actor anonymous() {
        return new Actor(ActorType.ANONYMOUS, null);
    }

    public static Actor system() {
        return new Actor(ActorType.SYSTEM, null);
    }

    public static Actor user(String userId) {
        return new Actor(ActorType.USER, userId);
    }

    public static Actor admin(String adminId) {
        return new Actor(ActorType.ADMIN, adminId);
    }

    public static Actor profile(String profileId) {
        return new Actor(ActorType.PROFILE, profileId);
    }

    public boolean authenticated() {
        return type == ActorType.USER || type == ActorType.ADMIN;
    }
}
