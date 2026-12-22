/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.texture.publication;

import im.xz.cn.infrastructure.persistence.UnitOfWork;
import im.xz.cn.texture.library.LibraryEntryRepository;
import im.xz.cn.texture.library.TextureUploadRepository;

import java.time.Clock;
import java.time.Instant;


public final class PublicationService {

    private final UnitOfWork unitOfWork;
    private final PublicationRepository publications;
    private final TextureUploadRepository uploads;
    private final LibraryEntryRepository library;
    private final Clock clock;

    public PublicationService(UnitOfWork unitOfWork,
                              PublicationRepository publications,
                              TextureUploadRepository uploads,
                              LibraryEntryRepository library) {
        this(unitOfWork, publications, uploads, library, Clock.systemUTC());
    }

    public PublicationService(UnitOfWork unitOfWork,
                              PublicationRepository publications,
                              TextureUploadRepository uploads,
                              LibraryEntryRepository library,
                              Clock clock) {
        this.unitOfWork = unitOfWork;
        this.publications = publications;
        this.uploads = uploads;
        this.library = library;
        this.clock = clock;
    }

    public TexturePublication publish(String publisherId, long assetId) {
        if (!uploads.hasActiveUpload(publisherId, assetId)) {
            throw new IllegalStateException("publish requires an active upload qualification");
        }
        Instant now = clock.instant();
        return unitOfWork.execute(connection -> {
            library.ensure(publisherId, assetId, now);
            return publications.publish(publisherId, assetId, now);
        });
    }

    public TexturePublication withdraw(String publisherId, long publicationId) {
        Instant now = clock.instant();
        return unitOfWork.execute(connection -> {
            TexturePublication publication = publications.findById(publicationId)
                    .orElseThrow(() -> new IllegalArgumentException("publication not found: " + publicationId));
            if (!publication.publisherId().equals(publisherId)) {
                throw new SecurityException("publication does not belong to publisher: " + publicationId);
            }
            return publications.withdraw(publicationId, now);
        });
    }
}
