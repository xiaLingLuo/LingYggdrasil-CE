/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.web;

import java.security.SecureRandom;
import java.util.Base64;

public final class Csp {

    private static final ThreadLocal<String> NONCE = new ThreadLocal<>();
    private static final SecureRandom RANDOM = new SecureRandom();

    private Csp() {}

    public static String newNonce() {
        byte[] bytes = new byte[16];
        RANDOM.nextBytes(bytes);
        String nonce = Base64.getEncoder().encodeToString(bytes);
        NONCE.set(nonce);
        return nonce;
    }

    public static String current() {
        return NONCE.get();
    }

    public static void clear() {
        NONCE.remove();
    }
}
