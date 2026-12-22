/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.interfaces;

import im.xz.cn.infrastructure.persistence.Jdbc;
import im.xz.cn.settings.RevisionConflictException;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;


public final class ApiErrorMapper {

    private ApiErrorMapper() {
    }

    public record ApiError(ApiErrorCode code, String message) {
        public Map<String, Object> toMap() {
            Map<String, Object> body = new LinkedHashMap<>();
            body.put("success", false);
            body.put("code", code.name());
            body.put("message", message);
            return body;
        }
    }

    public static ApiError map(Throwable error) {
        if (error == null) {
            return new ApiError(ApiErrorCode.INTERNAL, "Internal server error");
        }
        if (error instanceof Jdbc.DataAccessException) {
            return new ApiError(ApiErrorCode.INTERNAL, "Internal server error");
        }
        if (error instanceof RevisionConflictException) {
            return new ApiError(ApiErrorCode.REVISION_CONFLICT,
                    "Settings were modified concurrently; reload and retry");
        }
        if (error instanceof IllegalArgumentException) {
            return new ApiError(ApiErrorCode.INVALID_ARGUMENT,
                    textOr(error, "Invalid argument"));
        }
        if (error instanceof SecurityException) {
            return new ApiError(ApiErrorCode.FORBIDDEN, "Forbidden");
        }
        if (error instanceof NoSuchElementException) {
            return new ApiError(ApiErrorCode.NOT_FOUND, "Not found");
        }
        if (error instanceof IllegalStateException) {
            return new ApiError(ApiErrorCode.CONFLICT, textOr(error, "State conflict"));
        }
        return new ApiError(ApiErrorCode.INTERNAL, "Internal server error");
    }

    private static String textOr(Throwable error, String fallback) {
        String message = error.getMessage();
        return message == null || message.isBlank() ? fallback : message;
    }
}
