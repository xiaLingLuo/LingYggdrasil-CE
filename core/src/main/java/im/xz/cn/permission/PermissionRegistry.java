/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.permission;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PermissionRegistry {
    public static final String BUILTIN_SOURCE = "LingYggdrasil";

    private static final PermissionRegistry INSTANCE = new PermissionRegistry();

    private final Map<String, List<PermissionNode>> bySource = new LinkedHashMap<>();
    private final List<String> sourceOrder = new ArrayList<>();
    private final Map<PermissionType, Set<String>> validKeys = new EnumMap<>(PermissionType.class);
    private final Map<String, Boolean> highRisk = new HashMap<>();

    private PermissionRegistry() {
        for (PermissionType type : PermissionType.values()) {
            validKeys.put(type, new LinkedHashSet<>());
        }
    }

    public static PermissionRegistry getInstance() {
        return INSTANCE;
    }

    public synchronized void registerSource(String source, List<PermissionNode> nodes) {
        if (source == null || source.isBlank()) return;
        if (nodes == null) nodes = List.of();
        if (!bySource.containsKey(source)) {
            sourceOrder.add(source);
        }
        bySource.put(source, List.copyOf(nodes));
        rebuild();
    }

    public synchronized void unregisterSource(String source) {
        if (bySource.remove(source) != null) {
            sourceOrder.remove(source);
            rebuild();
        }
    }

    private void rebuild() {
        for (Set<String> keys : validKeys.values()) keys.clear();
        highRisk.clear();
        for (String source : sourceOrder) {
            for (PermissionNode node : bySource.get(source)) {
                validKeys.get(node.type()).add(node.key());
                if (node.highRisk()) highRisk.put(node.key(), Boolean.TRUE);
            }
        }
    }

    public synchronized List<PermissionNode> all(PermissionType type) {
        List<PermissionNode> result = new ArrayList<>();
        Set<String> seen = new LinkedHashSet<>();
        for (String source : sourceOrder) {
            for (PermissionNode node : bySource.get(source)) {
                if (node.type() == type && seen.add(node.key())) {
                    result.add(node);
                }
            }
        }
        return result;
    }

    public synchronized Set<String> validKeys(PermissionType type) {
        return Set.copyOf(validKeys.get(type));
    }

    public synchronized boolean isHighRisk(String key) {
        return Boolean.TRUE.equals(highRisk.get(key));
    }

    public synchronized List<String> sources() {
        return List.copyOf(sourceOrder);
    }

    public synchronized List<PermissionNode> nodesOfSource(String source) {
        List<PermissionNode> nodes = bySource.get(source);
        return nodes == null ? List.of() : List.copyOf(nodes);
    }
}
