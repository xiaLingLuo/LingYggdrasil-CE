/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.user;

import im.xz.cn.i18n.I18n;
import im.xz.cn.security.UserPermissions;
import im.xz.cn.texture.asset.TextureType;
import io.javalin.http.Context;

import java.util.Map;


public final class UserAccessGuard {

    private UserAccessGuard() {
    }

    public static boolean requireTexture(Context ctx, TextureType type) {
        return require(ctx, type == TextureType.CAPE ? "user.capes" : "user.skins");
    }

    public static boolean requireAnyTexture(Context ctx) {
        if (UserPermissions.has("user.skins") || UserPermissions.has("user.capes")) {
            return true;
        }
        forbidden(ctx);
        return false;
    }

    public static boolean require(Context ctx, String permission) {
        if (UserPermissions.has(permission)) {
            return true;
        }
        forbidden(ctx);
        return false;
    }

    private static void forbidden(Context ctx) {
        ctx.status(403).json(Map.of("success", false, "code", "FORBIDDEN",
                "message", I18n.t("msg.noPermission")));
    }
}
