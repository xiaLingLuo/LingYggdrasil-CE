/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.common;

public final class ReferenceType {
    public static final String SELF = "self";
    public static final String PUBLIC = "public";
    public static final String FRIEND_PREFIX = "friend:";

    private ReferenceType() {}

    public static String friend(String friendCode) {
        return friendCode == null ? FRIEND_PREFIX : FRIEND_PREFIX + friendCode;
    }

    public static boolean isSelf(String type) {
        return type == null || type.isBlank() || SELF.equalsIgnoreCase(type);
    }

    public static boolean isPublic(String type) {
        return PUBLIC.equalsIgnoreCase(type);
    }

    public static boolean isFriend(String type) {
        return type != null && type.regionMatches(true, 0, FRIEND_PREFIX, 0, FRIEND_PREFIX.length());
    }

    public static String friendCode(String type) {
        return isFriend(type) ? type.substring(FRIEND_PREFIX.length()) : null;
    }
}
