/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
(function() {
    const form = document.getElementById('loginForm');
    if (!form) return;

    const savedUser = localStorage.getItem('ling_username');
    if (savedUser) {
        document.getElementById('username').value = savedUser;
    }

    form.addEventListener('submit', async function(e) {
        e.preventDefault();
        const username = document.getElementById('username').value.trim();
        const password = document.getElementById('password').value;
        const errorDiv = document.getElementById('loginError');

        if (!username || !password) {
            showError(errorDiv, t('auth.login.fillAll'));
            return;
        }

        const submitBtn = form.querySelector('button[type="submit"]');
        submitBtn.disabled = true;
        submitBtn.textContent = t('auth.login.signingIn');

        try {
            const resp = await fetch('/api/login', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json', 'X-CSRF-Token': (window.CSRF_TOKEN || '') },
                body: JSON.stringify({ username, password })
            });
            const data = await resp.json();

            if (data.success) {
                localStorage.setItem('ling_username', username);
                window.location.href = data.redirect || '/dashboard';
            } else {
                showError(errorDiv, data.message || t('auth.login.failed'));
                submitBtn.disabled = false;
                submitBtn.textContent = t('auth.login.submit');
            }
        } catch (err) {
            showError(errorDiv, t('common.networkError'));
            submitBtn.disabled = false;
            submitBtn.textContent = t('auth.login.submit');
        }
    });

    function showError(div, msg) {
        div.innerHTML = '<i class="fas fa-circle-xmark"></i> ' + msg;
        div.style.display = 'flex';
        div.style.animation = 'none';
        void div.offsetWidth;
        div.style.animation = 'slideDown 0.3s ease';
    }
})();
