/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.sharing;

import im.xz.cn.infrastructure.persistence.UnitOfWork;
import im.xz.cn.texture.library.TextureUpload;
import im.xz.cn.texture.library.TextureUploadRepository;

import java.time.Clock;
import java.time.Instant;


public final class TextureSharingService {

    
    @FunctionalInterface
    public interface FriendshipPolicy {
        boolean areFriends(String userA, String userB);
    }

    private final UnitOfWork unitOfWork;
    private final TextureUploadRepository uploads;
    private final ShareGrantRepository grants;
    private final FriendshipPolicy friendships;
    private final Clock clock;

    public TextureSharingService(UnitOfWork unitOfWork,
                                 TextureUploadRepository uploads,
                                 ShareGrantRepository grants,
                                 FriendshipPolicy friendships) {
        this(unitOfWork, uploads, grants, friendships, Clock.systemUTC());
    }

    public TextureSharingService(UnitOfWork unitOfWork,
                                 TextureUploadRepository uploads,
                                 ShareGrantRepository grants,
                                 FriendshipPolicy friendships,
                                 Clock clock) {
        this.unitOfWork = unitOfWork;
        this.uploads = uploads;
        this.grants = grants;
        this.friendships = friendships;
        this.clock = clock;
    }

    public TextureShareGrant share(String ownerId, String recipientId, long assetId) {
        if (ownerId.equals(recipientId)) {
            throw new IllegalArgumentException("cannot share with yourself");
        }
        if (!uploads.hasActiveUpload(ownerId, assetId)) {
            throw new IllegalStateException("only own active uploads can be shared");
        }
        if (!friendships.areFriends(ownerId, recipientId)) {
            throw new SecurityException("share target is not a friend");
        }
        TextureUpload upload = uploads.findByUserAndAsset(ownerId, assetId).orElseThrow();
        Instant now = clock.instant();
        return unitOfWork.execute(connection ->
                grants.create(upload.id(), ownerId, recipientId, assetId, now));
    }

    public TextureShareGrant revoke(String ownerId, long grantId) {
        Instant now = clock.instant();
        return unitOfWork.execute(connection -> grants.revokeByOwner(ownerId, grantId, now));
    }

    public TextureShareGrant receiverRemove(String recipientId, long grantId) {
        Instant now = clock.instant();
        return unitOfWork.execute(connection -> grants.removeByRecipient(recipientId, grantId, now));
    }
}
