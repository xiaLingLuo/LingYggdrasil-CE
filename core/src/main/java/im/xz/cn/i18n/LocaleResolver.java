/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.i18n;

public final class LocaleResolver {
    private LocaleResolver() {
    }

    public static String normalize(String tag) {
        return LanguageRegistry.normalize(tag);
    }

    public static String fromAcceptLanguage(String header) {
        if (header == null || header.isBlank()) return null;
        for (String part : header.split(",")) {
            String tag = part.split(";")[0].trim();
            if (tag.isEmpty()) continue;
            String matched = LanguageRegistry.match(tag);
            if (matched != null) return matched;
        }
        return null;
    }

    public static boolean isSupported(String locale) {
        return LanguageRegistry.isSupported(locale);
    }

    public static String defaultLocale() {
        return LanguageRegistry.defaultLocale();
    }
}
