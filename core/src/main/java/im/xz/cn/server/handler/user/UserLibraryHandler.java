/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server.handler.user;

import im.xz.cn.auth.SessionManager;
import im.xz.cn.database.DatabaseManager;
import im.xz.cn.texture.library.LibraryEntry;
import im.xz.cn.texture.library.LibraryEntryRepository;
import io.javalin.http.Context;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class UserLibraryHandler {

    private final LibraryEntryRepository library;

    public UserLibraryHandler(DatabaseManager database) {
        this.library = new LibraryEntryRepository(database);
    }

    public void list(Context ctx) {
        String userId = SessionManager.getUserId(ctx);
        if (userId == null) {
            ctx.status(401).json(Map.of("success", false, "code", "UNAUTHORIZED",
                    "message", "Login required"));
            return;
        }
        List<Map<String, Object>> items = new ArrayList<>();
        for (LibraryEntry entry : library.findByUser(userId)) {
            Map<String, Object> item = new LinkedHashMap<>();
            item.put("id", entry.id());
            item.put("assetId", entry.assetId());
            item.put("alias", entry.alias());
            item.put("hidden", entry.hidden());
            item.put("createdAt", entry.createdAt() == null ? null : entry.createdAt().toString());
            items.add(item);
        }
        ctx.json(Map.of("success", true, "items", items));
    }
}
