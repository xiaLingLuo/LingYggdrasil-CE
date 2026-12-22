/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.spi;

import java.util.concurrent.TimeUnit;


public interface PluginScheduler {

    interface Cancellable {
        void cancel();
    }

    Cancellable runAsync(Runnable task);

    Cancellable schedule(Runnable task, long delay, TimeUnit unit);

    Cancellable scheduleAtFixedRate(Runnable task, long initialDelay, long period, TimeUnit unit);
}
