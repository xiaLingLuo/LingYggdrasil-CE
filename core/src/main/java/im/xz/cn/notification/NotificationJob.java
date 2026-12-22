/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.notification;

import java.time.Instant;


public record NotificationJob(
        long id,
        String type,
        String target,
        String payloadJson,
        String locale,
        NotificationState state,
        int attempts,
        Instant nextAttemptAt,
        String idempotencyKey,
        Instant createdAt
) {

    public NotificationJob {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("type is required");
        }
        if (state == null) {
            throw new IllegalArgumentException("state is required");
        }
    }

    public boolean terminal() {
        return state == NotificationState.SENT || state == NotificationState.FAILED;
    }
}
