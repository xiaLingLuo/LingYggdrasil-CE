/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration.plan;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;
import im.xz.cn.migration.detection.LegacySchemaDetector;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;


public final class MigrationPlanner {

    private final DatabaseManager database;

    public MigrationPlanner(DatabaseManager database) {
        this.database = database;
    }

    public MigrationPlan plan(boolean includeSecrets) {
        LegacySchemaDetector.Detection detection = new LegacySchemaDetector(database).detect();
        List<MigrationPlan.Step> steps = new ArrayList<>();
        List<String> warnings = new ArrayList<>();

        long textures = detection.counts().getOrDefault("selfTextures", 0L);
        if (textures > 0) {
            steps.add(new MigrationPlan.Step("texture",
                    "blob/asset/upload/library/publication/互动/授权", textures));
        }
        long profiles = count("player_profiles");
        if (profiles > 0) {
            steps.add(new MigrationPlan.Step("profiles", "角色纹理绑定", profiles));
        }
        long settings = count("system_settings");
        if (settings > 0) {
            steps.add(new MigrationPlan.Step("config", "类型化配置组", settings));
        }
        steps.add(new MigrationPlan.Step("identity", "权限组与节点",
                count("user_perm_group")));
        steps.add(new MigrationPlan.Step("social", "好友/申请/拉黑",
                count("friends") + count("confirming_friends") + count("blocked_users")));
        steps.add(new MigrationPlan.Step("sessions", "旧会话令牌失效（需重新登录）",
                count("auth_tokens")));
        if (includeSecrets) {
            steps.add(new MigrationPlan.Step("secrets", "ENC: 密文 → secret_store",
                    count("system_settings")));
        } else {
            warnings.add("secrets step skipped (--keyfile not provided)");
        }

        if (!detection.installed()) {
            warnings.add("legacy installation not detected; verify --sqlite path");
        }
        if (detection.newSchemaReady()) {
            warnings.add("target schema already present; steps are idempotent but re-verify counts");
        }
        return new MigrationPlan(detection.databaseType(), detection.installed(),
                detection.newSchemaReady(), steps, warnings, Instant.now());
    }

    private long count(String table) {
        try {
            return Jdbc.queryCount(database, "SELECT COUNT(*) FROM " + table);
        } catch (RuntimeException missingTable) {
            return 0L;
        }
    }
}
