/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.profile;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.security.ConfigCipher;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import java.util.Locale;
import java.util.Optional;


public final class ProfileCredentialService {

    private final ProfileCredentialRepository credentials;

    public ProfileCredentialService(DatabaseManager database) {
        this.credentials = new ProfileCredentialRepository(database);
    }

    
    public String reveal(String profileId, String legacyToken) {
        Optional<ProfileCredentialRepository.Credential> credential = credentials.find(profileId);
        if (credential.isPresent()) {
            try {
                return ConfigCipher.decrypt(credential.get().keyCipher());
            } catch (RuntimeException error) {
                return "";
            }
        }
        if (legacyToken != null && !legacyToken.isEmpty()) {
            store(profileId, legacyToken);
            return legacyToken;
        }
        return "";
    }

    
    public void rotate(String profileId, String plaintext) {
        if (plaintext == null || plaintext.isBlank()) {
            throw new IllegalArgumentException("world tree key must not be blank");
        }
        store(profileId, plaintext);
    }

    public Optional<ProfileCredentialRepository.Credential> find(String profileId) {
        return credentials.find(profileId);
    }

    public void delete(String profileId) {
        credentials.delete(profileId);
    }

    private void store(String profileId, String plaintext) {
        String cipher = ConfigCipher.encrypt(plaintext);
        String digest = sha256Hex(plaintext);
        credentials.upsert(profileId, cipher, digest, 1);
    }

    public static String sha256Hex(String value) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(digest.digest(value.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception error) {
            throw new IllegalStateException("SHA-256 unavailable", error);
        }
    }

    public static String displayMask(String plaintext) {
        if (plaintext == null || plaintext.isEmpty()) {
            return "";
        }
        return plaintext.substring(0, Math.min(4, plaintext.length())) + "****";
    }

    public static String normalizeKey(String raw) {
        return raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
    }
}
