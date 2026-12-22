/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.infrastructure.sql;


public interface SqlDialect {

    
    String id();

    
    String autoIncrementPrimaryKey();

    
    String bigIntType();

    
    String textType(int length);

    
    String booleanType();

    
    String timestampType();

    
    String limitOffset(String sql, int limit, int offset);

    
    String escapeLike(String raw);

    
    boolean supportsTransactionalDdl();
}
