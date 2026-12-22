/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.common;

import java.security.SecureRandom;

public class VerificationCode {
    private static final int CODE_LENGTH = 8;
    private static final int EXPIRY_SECONDS = 300;

    public static String generate() {
        SecureRandom random = new SecureRandom();
        return String.format("%08d", random.nextInt(100000000));
    }

    public static int getExpirySeconds() {
        return EXPIRY_SECONDS;
    }
}
