/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.profile;

import im.xz.cn.database.DatabaseManager;
import im.xz.cn.model.PlayerProfile;
import im.xz.cn.texture.asset.TextureAssetRepository;
import im.xz.cn.texture.asset.TextureBlobRepository;


public final class ProfileTextureResolver {

    private final ProfileTextureBindingRepository bindings;
    private final TextureAssetRepository assets;
    private final TextureBlobRepository blobs;

    public ProfileTextureResolver(DatabaseManager database) {
        this.bindings = new ProfileTextureBindingRepository(database);
        this.assets = new TextureAssetRepository(database);
        this.blobs = new TextureBlobRepository(database);
    }

    
    public String hashFor(PlayerProfile profile, String slot) {
        if (profile == null) {
            return null;
        }
        String normalized = "CAPE".equalsIgnoreCase(slot) ? "CAPE" : "SKIN";
        var binding = bindings.find(profile.getId(), normalized);
        if (binding.isPresent()) {
            String hash = assets.findById(binding.get().assetId())
                    .filter(asset -> asset.state() == im.xz.cn.texture.asset.TextureAsset.AssetState.READY)
                    .flatMap(asset -> blobs.findById(asset.blobId()))
                    .filter(blob -> blob.state() == im.xz.cn.texture.asset.BlobState.READY)
                    .map(blob -> blob.sha256())
                    .orElse(null);
            
            return hash == null || hash.isBlank() ? null : hash;
        }
        return "CAPE".equals(normalized) ? profile.getCapeHash() : profile.getSkinHash();
    }

    
    public boolean hasBinding(String profileId, String slot) {
        String normalized = "CAPE".equalsIgnoreCase(slot) ? "CAPE" : "SKIN";
        return bindings.find(profileId, normalized).isPresent();
    }
}
