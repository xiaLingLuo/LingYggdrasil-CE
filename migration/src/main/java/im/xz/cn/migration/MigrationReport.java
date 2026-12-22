/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public final class MigrationReport {

    private final String stepId;
    private final Map<String, Long> counters = new LinkedHashMap<>();
    private final List<String> warnings = new ArrayList<>();

    public MigrationReport(String stepId) {
        this.stepId = stepId;
    }

    public String stepId() {
        return stepId;
    }

    public void add(String counter, long delta) {
        counters.merge(counter, delta, Long::sum);
    }

    public void warn(String message) {
        warnings.add(message);
    }

    public Map<String, Long> counters() {
        return Map.copyOf(counters);
    }

    public List<String> warnings() {
        return List.copyOf(warnings);
    }

    public long get(String counter) {
        return counters.getOrDefault(counter, 0L);
    }

    
    public boolean hasFailures() {
        return get("failedTextures") > 0 || get("failedFiles") > 0
                || get("skippedMissingFiles") > 0;
    }

    public String toText() {
        StringBuilder builder = new StringBuilder();
        builder.append("step=").append(stepId).append('\n');
        counters.forEach((key, value) -> builder.append("  ").append(key).append('=').append(value).append('\n'));
        if (!warnings.isEmpty()) {
            builder.append("  warnings=").append(warnings.size()).append('\n');
            for (String warning : warnings) {
                builder.append("    - ").append(warning).append('\n');
            }
        }
        return builder.toString();
    }
}
