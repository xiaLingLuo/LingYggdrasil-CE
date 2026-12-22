/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.infrastructure.persistence;

import im.xz.cn.database.DatabaseManager;


public final class LegacyUpgradeGuard {

    private LegacyUpgradeGuard() {
    }

    public static void requireMigrated(DatabaseManager database) {
        if (tableExists(database, "texture_assets") && tableExists(database, "instance_meta")
                && hasSchemaVersion(database)) {
            return;
        }
        if (!tableExists(database, "users")) {
            return;
        }
        long users = count(database, "users");
        long legacyTextures = tableExists(database, "textures") ? count(database, "textures") : 0;
        if (users == 0 && legacyTextures == 0) {
            return;
        }
        throw new IllegalStateException(
                "检测到未迁移的旧数据库。请先停止主程序并运行 LingYggdrasil-migrator "
                        + "detect/plan/all/verify（含 secrets）后再启动。");
    }

    private static boolean hasSchemaVersion(DatabaseManager database) {
        try {
            return Jdbc.queryCount(database,
                    "SELECT COUNT(*) FROM instance_meta WHERE meta_key = 'schema_version'") > 0;
        } catch (RuntimeException error) {
            return false;
        }
    }

    private static long count(DatabaseManager database, String table) {
        try {
            return Jdbc.queryCount(database, "SELECT COUNT(*) FROM " + table);
        } catch (RuntimeException error) {
            return 0;
        }
    }

    private static boolean tableExists(DatabaseManager database, String table) {
        try (java.sql.Connection connection = database.getConnection();
             java.sql.ResultSet tables = connection.getMetaData()
                     .getTables(null, null, table, new String[]{"TABLE"})) {
            return tables.next();
        } catch (java.sql.SQLException error) {
            return false;
        }
    }
}
