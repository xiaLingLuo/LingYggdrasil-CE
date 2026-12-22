/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.i18n;

public final class LocaleContext {
    private static final ThreadLocal<String> CURRENT = new ThreadLocal<>();

    private LocaleContext() {
    }

    public static void set(String locale) {
        CURRENT.set(locale);
    }

    public static String get() {
        String value = CURRENT.get();
        return value == null ? I18n.defaultLocale() : value;
    }

    public static void clear() {
        CURRENT.remove();
    }
}
