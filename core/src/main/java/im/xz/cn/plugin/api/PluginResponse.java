/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.api;

public interface PluginResponse {

    PluginResponse status(int status);

    PluginResponse contentType(String contentType);

    PluginResponse header(String name, String value);

    void text(String value);

    void html(String value);

    void json(Object value);
}
