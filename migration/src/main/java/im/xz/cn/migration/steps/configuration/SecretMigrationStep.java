/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration.steps.configuration;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.infrastructure.persistence.Jdbc;
import im.xz.cn.migration.MigrationMappingStore;
import im.xz.cn.migration.MigrationReport;
import im.xz.cn.migration.legacy.v2_3_16.LegacyConfigCipher;
import im.xz.cn.settings.AesGcmSecretProvider;
import im.xz.cn.settings.SecretProvider;
import im.xz.cn.settings.SecretStore;


public final class SecretMigrationStep {

    public static final String STEP_ID = "v2_3_16.secrets.001";

    private final DatabaseManager database;
    private final SecretStore secrets;
    private final byte[] legacyKey;
    private final MigrationMappingStore mappings;

    public SecretMigrationStep(DatabaseManager database, byte[] legacyKey) {
        this.database = database;
        this.legacyKey = legacyKey;
        this.secrets = new SecretStore(database, AesGcmSecretProvider.singleKey(legacyKey));
        this.mappings = new MigrationMappingStore(database);
    }

    public MigrationReport run() {
        MigrationReport report = new MigrationReport(STEP_ID);
        Jdbc.queryMany(database, resultSet -> new SettingRow(
                        resultSet.getString("setting_key"),
                        resultSet.getString("setting_value")),
                "SELECT setting_key, setting_value FROM system_settings ORDER BY setting_key")
                .forEach(row -> migrate(row, report));
        report.add("mappingSecrets", mappings.count("secret"));
        return report;
    }

    private void migrate(SettingRow row, MigrationReport report) {
        if (!LegacyConfigCipher.isEncrypted(row.value())) {
            return;
        }
        report.add("encryptedSeen", 1);
        if (mappings.find("secret", row.key()).isPresent()) {
            report.add("skippedAlreadyMigrated", 1);
            return;
        }
        String name = "legacy:" + row.key();
        try {
            String plaintext = LegacyConfigCipher.decrypt(row.value(), legacyKey);
            secrets.put(name, plaintext, "legacy.config:" + row.key());
            mappings.record("secret", row.key(), name, "legacy");
            report.add("secretsMigrated", 1);
        } catch (RuntimeException error) {
            report.add("secretsFailed", 1);
            report.warn("cannot decrypt legacy secret for key " + row.key() + ": " + error.getMessage());
        }
    }

    private record SettingRow(String key, String value) {
    }
}
