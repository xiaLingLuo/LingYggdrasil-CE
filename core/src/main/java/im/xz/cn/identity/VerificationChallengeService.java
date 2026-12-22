/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.identity;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.HexFormat;


public final class VerificationChallengeService {

    private static final SecureRandom RANDOM = new SecureRandom();
    private static final long TTL_SECONDS = 300;

    private final DatabaseManager database;

    public VerificationChallengeService(DatabaseManager database) {
        this.database = database;
    }

    public String issue(String purpose, String subjectId, String target) {
        byte[] raw = new byte[32];
        RANDOM.nextBytes(raw);
        String token = Base64.getUrlEncoder().withoutPadding().encodeToString(raw);
        Instant now = Instant.now();
        Jdbc.insert(database,
                "INSERT INTO verification_challenges (purpose, subject_id, target, digest,"
                        + " expires_at, remaining_attempts) VALUES (?, ?, ?, ?, ?, ?)",
                purpose, subjectId, target, digest(token),
                Jdbc.writeInstant(now.plusSeconds(TTL_SECONDS)), 1);
        return token;
    }

    
    public boolean consume(String purpose, String subjectId, String token) {
        if (token == null || token.isBlank()) {
            return false;
        }
        String digest = digest(token.trim());
        int updated = Jdbc.update(database,
                "UPDATE verification_challenges SET consumed_at = ?"
                        + " WHERE purpose = ? AND subject_id = ? AND digest = ?"
                        + " AND consumed_at IS NULL AND expires_at > ?",
                Jdbc.writeInstant(Instant.now()), purpose, subjectId, digest,
                Jdbc.writeInstant(Instant.now()));
        return updated == 1;
    }

    private static String digest(String token) {
        try {
            MessageDigest sha = MessageDigest.getInstance("SHA-256");
            return HexFormat.of().formatHex(sha.digest(token.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception error) {
            throw new IllegalStateException("SHA-256 unavailable", error);
        }
    }
}
