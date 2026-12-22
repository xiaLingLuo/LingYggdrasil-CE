/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */

function downloadLog() {
    fetch('/logs/download').then(function (res) {
        if (res.ok) {
            return res.blob().then(function (blob) {
                var url = URL.createObjectURL(blob);
                var a = document.createElement('a');
                a.href = url;
                a.download = 'user-log.txt';
                document.body.appendChild(a);
                a.click();
                a.remove();
                URL.revokeObjectURL(url);
            });
        }
        return res.json().then(function (data) {
            showToast((data && data.message) || t('common.failed'), 'error');
        }).catch(function () {
            showToast(t('common.failed'), 'error');
        });
    }).catch(function () {
        showToast(t('common.networkError'), 'error');
    });
}

function clearLog() {
    showConfirmDialog(t('user.logs.clearConfirm'), async function () {
        try {
            var res = await fetch('/logs/clear', {
                method: 'POST',
                headers: { 'X-CSRF-Token': (window.CSRF_TOKEN || '') }
            });
            var data = await res.json();
            showToast(data.message || (data.success ? t('user.logs.cleared') : t('common.failed')),
                data.success ? 'success' : 'error');
            if (data.success) location.reload();
        } catch (err) {
            showToast(t('common.networkError'), 'error');
        }
    });
}
