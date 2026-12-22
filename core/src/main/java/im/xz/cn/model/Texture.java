/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.model;

import java.sql.ResultSet;
import java.sql.SQLException;

public class Texture {
    private String id;
    private String userId;
    private String type;
    private String hash;
    private String alias;
    private String originalName;
    private long size;
    private String contentType;
    private String createdAt;
    private String referenceType;
    private String refOwnerId;
    private String refCreatedAt;

    public Texture() {}

    public Texture(String id, String userId, String type, String hash, String alias,
                   String originalName, long size, String contentType, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.hash = hash;
        this.alias = alias;
        this.originalName = originalName;
        this.size = size;
        this.contentType = contentType;
        this.createdAt = createdAt;
        this.referenceType = "self";
    }

    public static Texture fromResultSet(ResultSet rs) throws SQLException {
        Texture t = new Texture(
            rs.getString("id"),
            rs.getString("user_id"),
            rs.getString("type"),
            rs.getString("hash"),
            rs.getString("alias"),
            rs.getString("original_name"),
            rs.getLong("size"),
            rs.getString("content_type"),
            rs.getString("created_at")
        );
        try { t.setReferenceType(rs.getString("reference_type")); } catch (SQLException ignored) {}
        try { t.setRefOwnerId(rs.getString("ref_owner_id")); } catch (SQLException ignored) {}
        try { t.setRefCreatedAt(rs.getString("ref_created_at")); } catch (SQLException ignored) {}
        return t;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getHash() { return hash; }
    public void setHash(String hash) { this.hash = hash; }

    public String getAlias() { return alias; }
    public void setAlias(String alias) { this.alias = alias; }

    public String getOriginalName() { return originalName; }
    public void setOriginalName(String originalName) { this.originalName = originalName; }

    public long getSize() { return size; }
    public void setSize(long size) { this.size = size; }

    public String getContentType() { return contentType; }
    public void setContentType(String contentType) { this.contentType = contentType; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getReferenceType() { return referenceType; }
    public void setReferenceType(String referenceType) { this.referenceType = referenceType; }

    public String getRefOwnerId() { return refOwnerId; }
    public void setRefOwnerId(String refOwnerId) { this.refOwnerId = refOwnerId; }

    public String getRefCreatedAt() { return refCreatedAt; }
    public void setRefCreatedAt(String refCreatedAt) { this.refCreatedAt = refCreatedAt; }
}
