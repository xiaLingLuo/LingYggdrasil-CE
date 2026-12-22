/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.runtime;

import im.xz.cn.plugin.spi.PluginScheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;


public final class PluginTaskScheduler implements PluginScheduler, AutoCloseable {

    private final ScheduledExecutorService executor;
    private final AtomicBoolean closed = new AtomicBoolean(false);

    public PluginTaskScheduler(String pluginId) {
        this.executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "plugin-" + pluginId);
            thread.setDaemon(true);
            return thread;
        });
    }

    @Override
    public Cancellable runAsync(Runnable task) {
        return wrap(executor.submit(guard(task)));
    }

    @Override
    public Cancellable schedule(Runnable task, long delay, TimeUnit unit) {
        return wrap(executor.schedule(guard(task), delay, unit));
    }

    @Override
    public Cancellable scheduleAtFixedRate(Runnable task, long initialDelay, long period, TimeUnit unit) {
        return wrap(executor.scheduleAtFixedRate(guard(task), initialDelay, period, unit));
    }

    private Runnable guard(Runnable task) {
        if (task == null) {
            throw new IllegalArgumentException("task is required");
        }
        return () -> {
            if (closed.get()) {
                return;
            }
            task.run();
        };
    }

    private Cancellable wrap(java.util.concurrent.Future<?> future) {
        return () -> future.cancel(false);
    }

    @Override
    public void close() {
        if (closed.compareAndSet(false, true)) {
            executor.shutdownNow();
        }
    }
}
