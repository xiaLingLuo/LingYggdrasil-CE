/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.admin;

import im.xz.cn.audit.AuditEventRepository;
import im.xz.cn.database.DatabaseManager;
import io.javalin.http.Context;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class AdminAuditHandler {

    private final AuditEventRepository audit;

    public AdminAuditHandler(DatabaseManager database) {
        this.audit = new AuditEventRepository(database);
    }

    public void list(Context ctx) {
        if (!im.xz.cn.security.AdminPermissions.require(ctx, "admin.system.view")) {
            return;
        }
        int limit = 100;
        String rawLimit = ctx.queryParam("limit");
        if (rawLimit != null && !rawLimit.isBlank()) {
            try {
                limit = Integer.parseInt(rawLimit.trim());
            } catch (NumberFormatException ignored) {
                limit = 100;
            }
        }
        List<Map<String, Object>> items = new ArrayList<>();
        for (AuditEventRepository.AuditEvent event : audit.recent(limit)) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", event.id());
            item.put("actorType", event.actorType());
            item.put("actorId", event.actorId());
            item.put("action", event.action());
            item.put("targetType", event.targetType());
            item.put("targetId", event.targetId());
            item.put("result", event.result());
            item.put("reason", event.reason());
            item.put("correlationId", event.correlationId());
            item.put("occurredAt", event.occurredAt() == null ? null : event.occurredAt().toString());
            items.add(item);
        }
        ctx.json(Map.of("success", true, "items", items));
    }
}
