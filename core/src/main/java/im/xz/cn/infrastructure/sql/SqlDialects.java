/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.infrastructure.sql;

import java.util.Locale;
import java.util.Map;


public final class SqlDialects {

    private static final Map<String, SqlDialect> BY_ID = Map.of(
            "sqlite", new SqliteDialect(),
            "mysql", new MySqlDialect()
    );

    private SqlDialects() {
    }

    public static SqlDialect of(String dbType) {
        String key = dbType == null ? "" : dbType.trim().toLowerCase(Locale.ROOT);
        SqlDialect dialect = BY_ID.get(key);
        if (dialect == null) {
            throw new UnsupportedDatabaseException(key);
        }
        return dialect;
    }

    public static SqlDialect sqlite() {
        return BY_ID.get("sqlite");
    }

    public static SqlDialect mysql() {
        return BY_ID.get("mysql");
    }

    
    public static final class UnsupportedDatabaseException extends IllegalArgumentException {
        private final String databaseType;

        public UnsupportedDatabaseException(String databaseType) {
            super("Unsupported database type: '" + databaseType
                    + "' (supported: sqlite, mysql; postgresql is not enabled)");
            this.databaseType = databaseType;
        }

        public String databaseType() {
            return databaseType;
        }
    }
}
