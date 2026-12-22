/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.rate;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class InstallRateLimiter {
    private static final int MAX_ATTEMPTS = 3;
    private static final long WINDOW_MS = 3600_000; 

    private final ConcurrentHashMap<String, CopyOnWriteArrayList<Long>> attempts = new ConcurrentHashMap<>();

    public boolean allow(String ip) {
        long now = System.currentTimeMillis();
        CopyOnWriteArrayList<Long> list = attempts.computeIfAbsent(ip, k -> new CopyOnWriteArrayList<>());
        
        list.removeIf(t -> now - t > WINDOW_MS);
        
        if (list.size() >= MAX_ATTEMPTS) {
            return false;
        }
        
        list.add(now);
        return true;
    }
}
