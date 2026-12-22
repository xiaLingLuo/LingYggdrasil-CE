/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import im.xz.cn.plugin.api.PluginRequest;
import im.xz.cn.security.AdminPermissions;
import im.xz.cn.security.UserPermissions;
import io.javalin.http.Context;

final class PluginRequestImpl implements PluginRequest {

    private final Context ctx;
    private final String suffix;

    PluginRequestImpl(Context ctx, String suffix) {
        this.ctx = ctx;
        this.suffix = suffix;
    }

    @Override
    public String method() {
        return ctx.method().name();
    }

    @Override
    public String path() {
        return ctx.path();
    }

    @Override
    public String suffix() {
        return suffix;
    }

    @Override
    public String pathParam(String name) {
        return ctx.pathParam(name);
    }

    @Override
    public String query(String name) {
        return ctx.queryParam(name);
    }

    @Override
    public String header(String name) {
        return ctx.header(name);
    }

    @Override
    public String body() {
        return ctx.body();
    }

    @Override
    public String sessionAttribute(String name) {
        Object value = ctx.sessionAttribute(name);
        return value == null ? null : String.valueOf(value);
    }

    @Override
    public boolean hasAdminPermission(String node) {
        return AdminPermissions.has(node);
    }

    @Override
    public boolean hasUserPermission(String node) {
        return UserPermissions.has(node);
    }
}
