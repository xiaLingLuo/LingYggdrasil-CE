/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.authorization;

import java.util.Collection;


public final class AccessPolicy {

    
    public static final String STATE_CANCELLED = "user.state.cancelled";
    public static final String STATE_ACCESSIBLE = "user.accessible";

    private AccessPolicy() {
    }

    
    public static boolean grantsCapability(Collection<String> grantedNodes, String capability) {
        if (capability == null || capability.isBlank()) {
            return false;
        }
        
        if (isStateNode(capability)) {
            return false;
        }
        if (grantedNodes == null || grantedNodes.isEmpty()) {
            return false;
        }
        for (String granted : grantedNodes) {
            if (matchesCapability(granted, capability)) {
                return true;
            }
        }
        return false;
    }

    
    public static boolean isStateNode(String node) {
        return node != null && node.contains(".state.");
    }

    public static boolean grantsCapability(Collection<String> grantedNodes, String capability, String wildcard) {
        return grantsCapability(grantedNodes, capability) || (wildcard != null && grantedNodes != null
                && grantedNodes.contains(wildcard));
    }

    
    public static boolean hasState(Collection<String> grantedNodes, String stateNode) {
        if (stateNode == null || stateNode.isBlank() || grantedNodes == null) {
            return false;
        }
        for (String granted : grantedNodes) {
            if (granted != null && granted.equals(stateNode)) {
                return true;
            }
        }
        return false;
    }

    
    public static boolean matchesCapability(String grantedNode, String capability) {
        if (grantedNode == null || grantedNode.isBlank() || capability == null) {
            return false;
        }
        String granted = grantedNode.trim();
        if ("*".equals(granted)) {
            return true;
        }
        if (granted.endsWith(".*")) {
            return capability.startsWith(granted.substring(0, granted.length() - 1));
        }
        return granted.equals(capability);
    }
}
