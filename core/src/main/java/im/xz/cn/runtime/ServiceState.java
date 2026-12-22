/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.runtime;


public enum ServiceState {
    DISABLED,
    STARTING,
    READY,
    DEGRADED,
    FAILED,
    STOPPING,
    STOPPED;

    public boolean isRunning() {
        return this == READY || this == DEGRADED || this == STARTING || this == STOPPING;
    }
}
