/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.api;

public interface PluginRequest {

    String method();

    String path();

    String suffix();

    String pathParam(String name);

    String query(String name);

    String header(String name);

    String body();

    String sessionAttribute(String name);

    boolean hasAdminPermission(String node);

    boolean hasUserPermission(String node);
}
