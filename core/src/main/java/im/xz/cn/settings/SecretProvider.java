/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.settings;


public interface SecretProvider {

    
    record SealedSecret(String algorithm, int keyVersion, String ciphertext) {
    }

    SealedSecret seal(String plaintext, String context);

    String open(SealedSecret secret, String context);

    
    int currentKeyVersion();
}
