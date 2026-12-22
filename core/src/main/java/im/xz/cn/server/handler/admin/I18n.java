/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.admin;

final class I18n {
    private I18n() {}

    static String t(String key, Object... args) {
        return im.xz.cn.i18n.AdminI18n.t(key, args);
    }

    static String tOrNull(String key) {
        return im.xz.cn.i18n.AdminI18n.tOrNull(key);
    }
}
