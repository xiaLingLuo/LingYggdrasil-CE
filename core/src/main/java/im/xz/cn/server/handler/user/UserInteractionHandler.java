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
import im.xz.cn.infrastructure.persistence.UnitOfWork;
import im.xz.cn.texture.interaction.InteractionCounts;
import im.xz.cn.texture.interaction.InteractionRepository;
import im.xz.cn.texture.interaction.InteractionService;
import im.xz.cn.texture.publication.PublicationRepository;
import io.javalin.http.Context;

import java.util.Map;


public class UserInteractionHandler {

    private final InteractionService interactions;

    public UserInteractionHandler(DatabaseManager database) {
        this.interactions = new InteractionService(new UnitOfWork(database),
                new PublicationRepository(database), new InteractionRepository(database));
    }

    public void like(Context ctx) {
        handle(ctx, false, false);
    }

    public void unlike(Context ctx) {
        handle(ctx, false, true);
    }

    public void favorite(Context ctx) {
        handle(ctx, true, false);
    }

    public void unfavorite(Context ctx) {
        handle(ctx, true, true);
    }

    private void handle(Context ctx, boolean favorite, boolean remove) {
        String userId = SessionManager.getUserId(ctx);
        if (userId == null) {
            ctx.status(401).json(Map.of("success", false, "code", "UNAUTHORIZED",
                    "message", "Login required"));
            return;
        }
        long publicationId;
        try {
            publicationId = Long.parseLong(ctx.pathParam("id"));
        } catch (NumberFormatException error) {
            ctx.status(400).json(Map.of("success", false, "code", "INVALID_ARGUMENT",
                    "message", "Invalid publication id"));
            return;
        }
        try {
            InteractionCounts counts = toggle(favorite, remove, userId, publicationId);
            ctx.json(Map.of("success", true,
                    "likes", counts.likes(),
                    "favorites", counts.favorites()));
        } catch (IllegalArgumentException | IllegalStateException error) {
            ctx.status(400).json(Map.of("success", false, "code", "INVALID_ARGUMENT",
                    "message", error.getMessage() == null ? "Invalid interaction" : error.getMessage()));
        }
    }

    private InteractionCounts toggle(boolean favorite, boolean remove, String userId, long publicationId) {
        if (favorite) {
            return remove ? interactions.unfavorite(userId, publicationId)
                    : interactions.favorite(userId, publicationId);
        }
        return remove ? interactions.unlike(userId, publicationId)
                : interactions.like(userId, publicationId);
    }
}
