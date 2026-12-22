/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.runtime;


public enum ServiceId {
    USER("user"),
    YGGDRASIL("yggdrasil"),
    ADMIN("admin"),
    INSTALL("install");

    private final String code;

    ServiceId(String code) {
        this.code = code;
    }

    public String code() {
        return code;
    }
}
