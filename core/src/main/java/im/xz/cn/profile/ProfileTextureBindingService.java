/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.profile;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.texture.asset.TextureAsset;
import im.xz.cn.texture.asset.TextureAssetRepository;
import im.xz.cn.texture.asset.TextureType;
import im.xz.cn.texture.library.TextureUploadRepository;
import im.xz.cn.texture.sharing.ShareGrantRepository;

import java.time.Instant;
import java.util.Locale;


public final class ProfileTextureBindingService {

    public enum Qualification {
        UPLOAD, SHARE_GRANT, PUBLIC
    }

    private final ProfileTextureBindingRepository bindings;
    private final TextureAssetRepository assets;
    private final TextureUploadRepository uploads;
    private final ShareGrantRepository grants;
    private final im.xz.cn.texture.publication.PublicationRepository publications;

    public ProfileTextureBindingService(DatabaseManager database) {
        this.bindings = new ProfileTextureBindingRepository(database);
        this.assets = new TextureAssetRepository(database);
        this.uploads = new TextureUploadRepository(database);
        this.grants = new ShareGrantRepository(database);
        this.publications = new im.xz.cn.texture.publication.PublicationRepository(database);
    }

    public Qualification apply(String profileId, String ownerUserId, String slot, long assetId, String skinModel) {
        TextureType type = parseSlot(slot);
        TextureAsset asset = assets.findById(assetId)
                .orElseThrow(() -> new IllegalArgumentException("asset not found: " + assetId));
        if (asset.type() != type) {
            throw new IllegalArgumentException("asset type does not match slot " + slot);
        }
        if (asset.state() != TextureAsset.AssetState.READY) {
            throw new IllegalArgumentException("texture is not available");
        }
        Qualification qualification;
        if (uploads.hasActiveUpload(ownerUserId, assetId)) {
            qualification = Qualification.UPLOAD;
        } else if (grants.hasActiveForRecipient(ownerUserId, assetId)) {
            qualification = Qualification.SHARE_GRANT;
        } else if (publications.hasAvailableForAsset(assetId)) {
            qualification = Qualification.PUBLIC;
        } else {
            throw new IllegalArgumentException("texture is neither uploaded, shared, nor public");
        }
        String model = normalizeModel(skinModel);
        bindings.upsert(profileId, type.name(), assetId, model, Instant.now());
        return qualification;
    }

    public java.util.Optional<ProfileTextureBindingRepository.Binding> find(String profileId, String slot) {
        return bindings.find(profileId, parseSlot(slot).name());
    }

    public void remove(String profileId, String slot) {
        bindings.remove(profileId, parseSlot(slot).name());
    }

    public void removeAll(String profileId) {
        bindings.removeByProfile(profileId);
    }

    private static TextureType parseSlot(String slot) {
        if (slot == null) {
            throw new IllegalArgumentException("slot is required");
        }
        try {
            return TextureType.valueOf(slot.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException error) {
            throw new IllegalArgumentException("invalid slot: " + slot);
        }
    }

    private static String normalizeModel(String skinModel) {
        if (skinModel == null || skinModel.isBlank()) {
            return "DEFAULT";
        }
        String model = skinModel.toUpperCase(Locale.ROOT);
        return "SLIM".equals(model) ? "SLIM" : "DEFAULT";
    }
}
