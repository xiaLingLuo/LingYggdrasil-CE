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

public class PlayerProfile {
    private String id;
    private String userId;
    private String name;
    private String skinHash;
    private String capeHash;
    private String skinModel;
    private String yggdrasilToken;
    private String createdAt;

    public PlayerProfile(String id, String userId, String name, String skinHash, String capeHash,
                         String skinModel, String yggdrasilToken, String createdAt) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.skinHash = skinHash;
        this.capeHash = capeHash;
        this.skinModel = skinModel;
        this.yggdrasilToken = yggdrasilToken;
        this.createdAt = createdAt;
    }

    public static PlayerProfile fromResultSet(ResultSet rs) throws SQLException {
        String id = rs.getString("id");
        String userId = null;
        try {
            userId = rs.getString("owner_user_id");
        } catch (SQLException ignored) {
            
        }
        if (userId == null || userId.isEmpty()) {
            userId = rs.getString("user_id");
        }
        String name = rs.getString("name");
        String skinHash = rs.getString("skin_hash");
        String capeHash = rs.getString("cape_hash");
        String skinModel = rs.getString("skin_model");
        if (skinModel == null || skinModel.isEmpty()) skinModel = "default";
        String yggdrasilToken = rs.getString("yggdrasil_token");
        String createdAt = rs.getString("created_at");
        return new PlayerProfile(id, userId, name, skinHash, capeHash, skinModel, yggdrasilToken, createdAt);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSkinHash() { return skinHash; }
    public void setSkinHash(String skinHash) { this.skinHash = skinHash; }

    public String getCapeHash() { return capeHash; }
    public void setCapeHash(String capeHash) { this.capeHash = capeHash; }

    public String getSkinModel() { return skinModel; }
    public void setSkinModel(String skinModel) { this.skinModel = skinModel; }

    public String getYggdrasilToken() { return yggdrasilToken; }
    public void setYggdrasilToken(String yggdrasilToken) { this.yggdrasilToken = yggdrasilToken; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
