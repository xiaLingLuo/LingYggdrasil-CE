/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin;

import im.xz.cn.plugin.api.PluginResponse;
import io.javalin.http.Context;

final class PluginResponseImpl implements PluginResponse {

    private final Context ctx;

    PluginResponseImpl(Context ctx) {
        this.ctx = ctx;
    }

    @Override
    public PluginResponse status(int status) {
        ctx.status(status);
        return this;
    }

    @Override
    public PluginResponse contentType(String contentType) {
        ctx.contentType(contentType);
        return this;
    }

    @Override
    public PluginResponse header(String name, String value) {
        ctx.header(name, value);
        return this;
    }

    @Override
    public void text(String value) {
        ctx.contentType("text/plain; charset=utf-8");
        ctx.result(value == null ? "" : value);
    }

    @Override
    public void html(String value) {
        ctx.contentType("text/html; charset=utf-8");
        ctx.result(value == null ? "" : value);
    }

    @Override
    public void json(Object value) {
        try {
            ctx.json(value);
        } catch (Exception e) {
            if (!ctx.res().isCommitted()) {
                ctx.status(500).result("{\"success\":false}");
            }
        }
    }
}
