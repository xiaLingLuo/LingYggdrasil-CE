/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.migration.plan;

import java.time.Instant;
import java.util.List;


public record MigrationPlan(
        String databaseType,
        boolean installed,
        boolean newSchemaReady,
        List<Step> steps,
        List<String> warnings,
        Instant generatedAt
) {

    public record Step(String command, String description, long items) {
    }

    public MigrationPlan {
        steps = List.copyOf(steps);
        warnings = List.copyOf(warnings);
    }

    public String toText() {
        StringBuilder text = new StringBuilder();
        text.append("plan generated=").append(generatedAt).append('\n');
        text.append("database=").append(databaseType)
                .append(" installed=").append(installed)
                .append(" newSchemaReady=").append(newSchemaReady).append('\n');
        if (steps.isEmpty()) {
            text.append("steps: none\n");
        } else {
            text.append("steps:\n");
            for (Step step : steps) {
                text.append("  - ").append(step.command())
                        .append(": ").append(step.description())
                        .append(" (items=").append(step.items()).append(")\n");
            }
        }
        for (String warning : warnings) {
            text.append("warning: ").append(warning).append('\n');
        }
        return text.toString();
    }
}
