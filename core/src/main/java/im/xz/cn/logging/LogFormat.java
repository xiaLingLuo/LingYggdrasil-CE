/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.logging;

public final class LogFormat {

    private LogFormat() {}

    public static String format(String message, Object... args) {
        if (message == null) return "";
        if (args == null || args.length == 0) return message;
        StringBuilder sb = new StringBuilder();
        int argIndex = 0;
        int cursor = 0;
        while (cursor < message.length()) {
            int idx = message.indexOf("{}", cursor);
            if (idx < 0 || argIndex >= args.length) {
                sb.append(message, cursor, message.length());
                break;
            }
            sb.append(message, cursor, idx);
            sb.append(args[argIndex] == null ? "null" : String.valueOf(args[argIndex]));
            argIndex++;
            cursor = idx + 2;
        }
        return sb.toString();
    }
}
