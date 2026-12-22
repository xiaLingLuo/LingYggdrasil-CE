/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.settings;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;
import im.xz.cn.logging.logApi;

import java.util.Map;


public final class SettingsSecretMigrator {

    private static final logApi log = logApi.getLogger(SettingsSecretMigrator.class);

    private SettingsSecretMigrator() {
    }

    public static void migrate(DatabaseManager database) {
        SecretStore store = SecretStore.create(database);
        migrate(database, store, "yggdrasil_private_key", "yggdrasil.private_key", "settings.yggdrasil");
        migrate(database, store, "mail_password", "mail.smtp_password", "settings.mail");
    }

    private static void migrate(DatabaseManager database, SecretStore store, String settingKey,
                                String secretName, String context) {
        try {
            for (Map.Entry<String, String> row : Jdbc.queryMany(database,
                    resultSet -> Map.entry(resultSet.getString("group_name"),
                            resultSet.getString("value_json")),
                    "SELECT group_name, value_json FROM settings WHERE setting_key = ?", settingKey)) {
                String value = row.getValue();
                if (value == null || value.isBlank()) continue;
                store.put(secretName, value, context);
                Jdbc.update(database,
                        "DELETE FROM settings WHERE group_name = ? AND setting_key = ?",
                        row.getKey(), settingKey);
                log.info("[Config] Migrated legacy secret {} from settings to secret_store", secretName);
            }
        } catch (RuntimeException error) {
            log.warn("[Config] Legacy secret migration skipped for {}: {}", secretName, error.getMessage());
        }
    }
}
