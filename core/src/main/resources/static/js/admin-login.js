/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
document.getElementById('loginForm').addEventListener('submit', async function(e) {
    e.preventDefault();

    const username = document.getElementById('username').value.trim();
    const password = document.getElementById('password').value;
    const errorMsg = document.getElementById('errorMsg');
    const btn = this.querySelector('.btn-login');

    errorMsg.style.display = 'none';
    btn.disabled = true;
    btn.textContent = t('admin.login.signingIn');

    try {
        const res = await fetch('/admin/api/login', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json', 'X-CSRF-Token': (window.CSRF_TOKEN || '') },
            body: JSON.stringify({ username, password })
        });
        const data = await res.json();

        if (data.success) {
            window.location.href = data.redirect || '/admin/dashboard';
        } else {
            errorMsg.textContent = data.message || t('admin.login.failed');
            errorMsg.style.display = 'block';
        }
    } catch (err) {
        errorMsg.textContent = t('common.networkError');
        errorMsg.style.display = 'block';
    } finally {
        btn.disabled = false;
        btn.textContent = t('admin.login.submit');
    }
});
