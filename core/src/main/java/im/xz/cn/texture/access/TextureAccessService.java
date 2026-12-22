/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.access;

import im.xz.cn.texture.library.TextureUploadRepository;
import im.xz.cn.texture.publication.PublicationRepository;
import im.xz.cn.texture.publication.TexturePublication;
import im.xz.cn.texture.sharing.ShareGrantRepository;

import java.util.EnumSet;
import java.util.Optional;


public final class TextureAccessService {

    private final TextureUploadRepository uploads;
    private final PublicationRepository publications;
    private final ShareGrantRepository grants;

    public TextureAccessService(TextureUploadRepository uploads,
                                PublicationRepository publications,
                                ShareGrantRepository grants) {
        this.uploads = uploads;
        this.publications = publications;
        this.grants = grants;
    }

    public TextureAccess evaluate(String userId, long assetId) {
        boolean hasUpload = uploads.hasActiveUpload(userId, assetId);
        boolean hasGrant = grants.hasActiveForRecipient(userId, assetId);
        boolean publicAvailable = publications.hasAvailableForAsset(assetId);
        return build(hasUpload, hasGrant, publicAvailable);
    }

    
    public TextureAccess evaluatePublication(String userId, long publicationId) {
        Optional<TexturePublication> publication = publications.findById(publicationId);
        if (publication.isEmpty()) {
            return TextureAccess.denied(false);
        }
        long assetId = publication.get().assetId();
        boolean hasUpload = uploads.hasActiveUpload(userId, assetId);
        boolean hasGrant = grants.hasActiveForRecipient(userId, assetId);
        boolean publicationAvailable = publication.get().available();
        boolean publicAvailable = publicationAvailable || publications.hasAvailableForAsset(assetId);
        return build(hasUpload, hasGrant, publicAvailable);
    }

    private static TextureAccess build(boolean hasUpload, boolean hasGrant, boolean publicAvailable) {
        EnumSet<AccessSource> sources = EnumSet.noneOf(AccessSource.class);
        if (hasUpload) {
            sources.add(AccessSource.UPLOAD);
        }
        if (hasGrant) {
            sources.add(AccessSource.SHARE_GRANT);
        }
        if (publicAvailable) {
            sources.add(AccessSource.PUBLIC);
        }
        return new TextureAccess(!sources.isEmpty(), publicAvailable, sources);
    }
}
