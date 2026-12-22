/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.audit;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;

import java.time.Instant;
import java.util.List;


public final class AuditEventRepository {

    public record AuditEvent(long id, String actorType, String actorId, String action,
                             String targetType, String targetId, String result, String reason,
                             String correlationId, Instant occurredAt) {
    }

    private final DatabaseManager database;

    public AuditEventRepository(DatabaseManager database) {
        this.database = database;
    }

    public void append(String actorType, String actorId, String action, String targetType,
                       String targetId, String result, String reason, String correlationId,
                       Instant occurredAt) {
        Jdbc.insert(database,
                "INSERT INTO audit_events (actor_type, actor_id, action, target_type, target_id,"
                        + " result, reason, correlation_id, occurred_at)"
                        + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)",
                actorType, actorId, action, targetType, targetId, result, reason, correlationId,
                Jdbc.writeInstant(occurredAt == null ? Instant.now() : occurredAt));
    }

    public List<AuditEvent> recent(int limit) {
        int safeLimit = Math.max(1, Math.min(limit, 500));
        return Jdbc.queryMany(database, resultSet -> new AuditEvent(
                        resultSet.getLong("id"),
                        resultSet.getString("actor_type"),
                        resultSet.getString("actor_id"),
                        resultSet.getString("action"),
                        resultSet.getString("target_type"),
                        resultSet.getString("target_id"),
                        resultSet.getString("result"),
                        resultSet.getString("reason"),
                        resultSet.getString("correlation_id"),
                        Jdbc.readInstant(resultSet, "occurred_at")),
                "SELECT * FROM audit_events ORDER BY id DESC LIMIT ?", safeLimit);
    }

    public long count() {
        return Jdbc.queryCount(database, "SELECT COUNT(*) FROM audit_events");
    }
}
