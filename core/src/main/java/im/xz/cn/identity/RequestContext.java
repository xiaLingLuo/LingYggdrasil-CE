/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.identity;

import java.util.Objects;
import java.util.UUID;


public record RequestContext(
        Actor actor,
        String serviceId,
        String locale,
        String clientIp,
        String correlationId
) {

    public RequestContext {
        Objects.requireNonNull(actor, "actor");
        if (serviceId == null || serviceId.isBlank()) {
            throw new IllegalArgumentException("serviceId is required");
        }
        if (correlationId == null || correlationId.isBlank()) {
            correlationId = UUID.randomUUID().toString();
        }
    }

    public static RequestContext anonymous(String serviceId, String locale, String clientIp) {
        return new RequestContext(Actor.anonymous(), serviceId, locale, clientIp, UUID.randomUUID().toString());
    }

    public RequestContext withActor(Actor newActor) {
        return new RequestContext(newActor, serviceId, locale, clientIp, correlationId);
    }
}
