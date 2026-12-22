/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.common;

import java.io.File;
import java.io.InputStream;

public final class AppIcons {

    public static final String EXTERNAL_DIR = "icons";
    public static final String DEFAULT_ICON = "app.ico";

    private static volatile boolean externalAvailable = false;

    private AppIcons() {}

    public static void init() {
        externalAvailable = new File(EXTERNAL_DIR).isDirectory();
    }

    public static boolean hasExternal() {
        return externalAvailable;
    }

    public static File externalFile(String name) {
        if (!isSafeName(name)) return null;
        File file = new File(EXTERNAL_DIR, name);
        return file.isFile() ? file : null;
    }

    public static InputStream builtinStream(String name) {
        if (!isSafeName(name)) return null;
        return AppIcons.class.getClassLoader().getResourceAsStream("icons/" + name);
    }

    private static boolean isSafeName(String name) {
        if (name == null || name.isEmpty() || name.contains("..")) return false;
        return name.matches("[A-Za-z0-9._-]+");
    }
}
