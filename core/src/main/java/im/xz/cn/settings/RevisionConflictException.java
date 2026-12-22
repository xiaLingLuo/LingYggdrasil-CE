/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.settings;


public final class RevisionConflictException extends RuntimeException {

    private final String group;
    private final long expectedRevision;
    private final long actualRevision;

    public RevisionConflictException(String group, long expectedRevision, long actualRevision) {
        super("settings revision conflict for group '" + group + "': expected "
                + expectedRevision + " but was " + actualRevision);
        this.group = group;
        this.expectedRevision = expectedRevision;
        this.actualRevision = actualRevision;
    }

    public String group() {
        return group;
    }

    public long expectedRevision() {
        return expectedRevision;
    }

    public long actualRevision() {
        return actualRevision;
    }
}
