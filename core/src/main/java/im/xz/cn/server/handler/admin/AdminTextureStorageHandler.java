/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.admin;

import im.xz.cn.common.IpUtil;
import im.xz.cn.config.SystemConfig;
import im.xz.cn.database.DatabaseManager;
import im.xz.cn.database.dao.CacheDao;
import im.xz.cn.logging.AuditLogger;
import im.xz.cn.texture.TextureService;
import im.xz.cn.texture.storage.TextureStorageReconciliationService;
import io.javalin.http.Context;

import java.util.LinkedHashMap;
import java.util.Map;


public class AdminTextureStorageHandler {

    private final TextureStorageReconciliationService service;

    public AdminTextureStorageHandler(DatabaseManager database) {
        this.service = new TextureStorageReconciliationService(database,
                new TextureService(SystemConfig.getInstance(), new CacheDao(database)));
    }

    public void report(Context ctx) {
        if (!im.xz.cn.security.AdminPermissions.require(ctx, "admin.skins.orphans")) {
            return;
        }
        TextureStorageReconciliationService.Report report = service.scan();
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("success", true);
        body.put("unregisteredFiles", report.unregisteredFiles());
        body.put("unreferencedBlobs", report.unreferencedBlobs());
        body.put("missingFiles", report.missingFiles());
        body.put("sampleUnregisteredHashes", report.sampleUnregisteredHashes());
        ctx.json(body);
    }

    public void cleanup(Context ctx) {
        if (!im.xz.cn.security.AdminPermissions.require(ctx, "admin.skins.orphans")) {
            return;
        }
        int deleted = service.deleteUnregisteredFiles();
        AuditLogger.logSensitiveOperation(ctx.sessionAttribute("adminUsername"),
                "DELETE_ORPHAN_TEXTURE_FILES:" + deleted, IpUtil.getClientIp(ctx));
        ctx.json(Map.of("success", true, "deletedFiles", deleted));
    }
}
