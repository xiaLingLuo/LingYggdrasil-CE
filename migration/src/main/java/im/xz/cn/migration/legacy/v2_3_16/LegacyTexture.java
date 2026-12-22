/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration.legacy.v2_3_16;


public record LegacyTexture(
        String id,
        String userId,
        String type,
        String hash,
        String alias,
        String originalName,
        Long size,
        String contentType,
        String createdAt,
        String referenceType,
        String refOwnerId
) {

    public boolean selfOwned() {
        return referenceType == null || referenceType.isBlank() || "self".equals(referenceType);
    }

    public boolean friendReference() {
        return referenceType != null && referenceType.startsWith("friend");
    }
}
