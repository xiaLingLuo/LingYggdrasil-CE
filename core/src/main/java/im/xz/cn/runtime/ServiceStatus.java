/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.runtime;


public record ServiceStatus(ServiceId id, ServiceState state, String failure) {

    public static ServiceStatus of(ServiceId id, ServiceState state) {
        return new ServiceStatus(id, state, null);
    }
}
