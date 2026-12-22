/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.plugin.bridge;

import im.xz.cn.plugin.api.PluginLogger;


public final class LegacyPluginLoggerAdapter implements PluginLogger {

    private final im.xz.cn.plugin.spi.PluginLogger delegate;

    public LegacyPluginLoggerAdapter(im.xz.cn.plugin.spi.PluginLogger delegate) {
        this.delegate = delegate;
    }

    @Override
    public void debug(String message, Object... arguments) {
        if (delegate != null) {
            delegate.info("[legacy-debug] " + message, arguments);
        }
    }

    @Override
    public void info(String message, Object... arguments) {
        if (delegate != null) {
            delegate.info(message, arguments);
        }
    }

    @Override
    public void warn(String message, Object... arguments) {
        if (delegate != null) {
            delegate.warn(message, arguments);
        }
    }

    @Override
    public void error(String message, Object... arguments) {
        if (delegate != null) {
            delegate.error(message, arguments);
        }
    }
}
