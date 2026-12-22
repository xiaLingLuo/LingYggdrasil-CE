/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.infrastructure.sql;


public final class MySqlDialect implements SqlDialect {

    @Override
    public String id() {
        return "mysql";
    }

    @Override
    public String autoIncrementPrimaryKey() {
        return "BIGINT AUTO_INCREMENT PRIMARY KEY";
    }

    @Override
    public String bigIntType() {
        return "BIGINT";
    }

    @Override
    public String textType(int length) {
        return length > 0 ? "VARCHAR(" + length + ")" : "LONGTEXT";
    }

    @Override
    public String booleanType() {
        return "TINYINT(1)";
    }

    @Override
    public String timestampType() {
        return "DATETIME(3)";
    }

    @Override
    public String limitOffset(String sql, int limit, int offset) {
        return sql + " LIMIT " + limit + " OFFSET " + offset;
    }

    @Override
    public String escapeLike(String raw) {
        if (raw == null) {
            return null;
        }
        return raw.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }

    @Override
    public boolean supportsTransactionalDdl() {
        return false;
    }
}
