/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.settings;

import im.xz.cn.database.DatabaseManager;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;


public final class SettingsService {

    
    public record GroupSnapshot(String group, long revision, Map<String, String> values) {
        public GroupSnapshot {
            values = values == null ? Map.of() : Map.copyOf(values);
        }

        public String get(String key) {
            return values.get(key);
        }
    }

    private final SettingsRepository repository;
    private final Map<String, AtomicReference<GroupSnapshot>> snapshots = new ConcurrentHashMap<>();

    public SettingsService(SettingsRepository repository) {
        this.repository = repository;
    }

    public static SettingsService create(DatabaseManager database) {
        return new SettingsService(new SettingsRepository(database));
    }

    
    public GroupSnapshot snapshot(String group) {
        return snapshots.computeIfAbsent(group, key -> new AtomicReference<>(
                new GroupSnapshot(group, repository.revision(group), repository.load(group)))).get();
    }

    
    public GroupSnapshot commit(String group, Map<String, String> values, long expectedRevision) {
        
        GroupSnapshot current = snapshot(group);
        Map<String, String> merged = new java.util.LinkedHashMap<>(current.values());
        if (values != null) {
            merged.putAll(values);
        }
        long newRevision = repository.save(group, merged, expectedRevision);
        GroupSnapshot snapshot = new GroupSnapshot(group, newRevision, merged);
        snapshots.computeIfAbsent(group, key -> new AtomicReference<>(snapshot)).set(snapshot);
        return snapshot;
    }
}
