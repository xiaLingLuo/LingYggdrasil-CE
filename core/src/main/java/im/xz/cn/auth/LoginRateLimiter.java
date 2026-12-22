/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.auth;


import im.xz.cn.i18n.I18n;
import im.xz.cn.config.SystemConfig;
import im.xz.cn.database.dao.CacheDao;

import java.util.Locale;

public class LoginRateLimiter {

    private final CacheDao cacheDao;

    public LoginRateLimiter(CacheDao cacheDao) {
        this.cacheDao = cacheDao;
    }

    public String checkRateLimit(String username, String clientIp) {
        String ipLockKey = "login_lockout_ip:" + clientIp;
        if (cacheDao.get(ipLockKey) != null) {
            return I18n.t("msg.loginTooFrequent");
        }
        String accountLockKey = "login_lockout_acct:" + username.toLowerCase(Locale.ROOT) + "|" + clientIp;
        if (cacheDao.get(accountLockKey) != null) {
            return I18n.t("msg.accountTempLocked");
        }
        return null;
    }

    
    public void recordFailure(String username, String clientIp) {
        SystemConfig cfg = SystemConfig.getInstance();
        int maxAttemptsPerIp = cfg.getLoginMaxAttemptsPerIp();
        int maxAttemptsPerAccount = cfg.getLoginMaxAttemptsPerAccount();
        int lockoutDuration = cfg.getLoginLockoutSeconds();
        int rateWindow = cfg.getLoginRateWindowSeconds();
        String ipLockKey = "login_lockout_ip:" + clientIp;
        String ipRateKey = "login_rate_ip:" + clientIp;
        int ipCount = cacheDao.incrementAndGet(ipRateKey, "rate_counter", rateWindow, true);
        if (ipCount > maxAttemptsPerIp) {
            cacheDao.put(ipLockKey, "locked", "rate_limit", lockoutDuration);
        }
        String accountLockKey = "login_lockout_acct:" + username.toLowerCase(Locale.ROOT) + "|" + clientIp;
        String accountRateKey = "login_rate_acct:" + username.toLowerCase(Locale.ROOT) + "|" + clientIp;
        int accountCount = cacheDao.incrementAndGet(accountRateKey, "rate_counter", rateWindow, true);
        if (accountCount > maxAttemptsPerAccount) {
            cacheDao.put(accountLockKey, "locked", "rate_limit", lockoutDuration);
        }
    }

    public void recordSuccess(String username, String clientIp) {
        String accountRateKey = "login_rate_acct:" + username.toLowerCase(Locale.ROOT) + "|" + clientIp;
        String accountLockKey = "login_lockout_acct:" + username.toLowerCase(Locale.ROOT) + "|" + clientIp;
        cacheDao.delete(accountRateKey);
        cacheDao.delete(accountLockKey);
    }
}
