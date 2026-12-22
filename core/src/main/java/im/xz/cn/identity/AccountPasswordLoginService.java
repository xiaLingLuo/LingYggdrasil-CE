/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.identity;

import im.xz.cn.auth.AuthService;
import im.xz.cn.model.PlayerProfile;
import im.xz.cn.model.User;

import java.util.List;


public final class AccountPasswordLoginService {

    public enum Status {
        
        OK,
        
        INVALID_CREDENTIALS,
        
        DISABLED,
        
        ACCOUNT_INACCESSIBLE,
        
        EMAIL_UNVERIFIED,
        
        NO_PROFILES
    }

    public record Result(Status status, User user, List<PlayerProfile> profiles) {
        public Result {
            profiles = profiles == null ? List.of() : List.copyOf(profiles);
        }

        public boolean ok() {
            return status == Status.OK;
        }
    }

    private final AuthService authService;
    private final UserPreferenceRepository preferences;
    private final boolean requireVerifiedEmail;

    public AccountPasswordLoginService(AuthService authService,
                                       UserPreferenceRepository preferences,
                                       boolean requireVerifiedEmail) {
        this.authService = authService;
        this.preferences = preferences;
        this.requireVerifiedEmail = requireVerifiedEmail;
    }

    public Result login(String identifier, String password, String clientIp) {
        if (identifier == null || identifier.isBlank() || password == null || password.isEmpty()) {
            return new Result(Status.INVALID_CREDENTIALS, null, List.of());
        }
        User user = authService.authenticateUser(identifier.trim(), password, clientIp);
        if (user == null) {
            return new Result(Status.INVALID_CREDENTIALS, null, List.of());
        }
        if (!preferences.isAccountPasswordLoginAllowed(user.getId())) {
            return new Result(Status.DISABLED, user, List.of());
        }
        if (!authService.isUserAccessible(user)) {
            return new Result(Status.ACCOUNT_INACCESSIBLE, user, List.of());
        }
        if (requireVerifiedEmail && !user.isEmailVerified()) {
            return new Result(Status.EMAIL_UNVERIFIED, user, List.of());
        }
        List<PlayerProfile> profiles = authService.getProfileDao().findByUserId(user.getId());
        if (profiles.isEmpty()) {
            return new Result(Status.NO_PROFILES, user, profiles);
        }
        return new Result(Status.OK, user, profiles);
    }
}
