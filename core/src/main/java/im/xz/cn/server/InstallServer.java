/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.server;

import io.javalin.Javalin;
import io.javalin.json.JavalinJackson;
import im.xz.cn.i18n.LocaleContext;
import im.xz.cn.i18n.LocaleResolver;
import im.xz.cn.server.handler.install.InstallHandler;
import im.xz.cn.web.ErrorPageHandler;

import im.xz.cn.logging.logApi;

public class InstallServer {
    private static final logApi logger = logApi.getLogger(InstallServer.class);

    private static final String BIND_HOST = "0.0.0.0";
    private static final int PORT = 35598;

    private Javalin app;

    public void start() {
        InstallHandler.setInstallServer(this);

        app = Javalin.create(config -> {
            config.http.defaultContentType = "text/html; charset=utf-8";
            im.xz.cn.bootstrap.ServerFactory.configureErrorHandling(config);
            config.jsonMapper(new JavalinJackson());

            config.routes.before(ctx -> {
                String lang = ctx.cookie("LING_INSTALL_LANG");
                if (lang == null) lang = LocaleResolver.fromAcceptLanguage(ctx.header("Accept-Language"));
                LocaleContext.set(LocaleResolver.normalize(lang));
            });
            config.routes.after(ctx -> LocaleContext.clear());

            config.routes.get("/", InstallHandler::renderInstallPage);
            config.routes.get("/icons/{name}", InstallHandler::serveIcon);
            config.routes.get("/api/status", InstallHandler::getStatus);
            config.routes.post("/api/install", InstallHandler::doInstall);
            ErrorPageHandler.register(config.routes);
        });

        app.start(BIND_HOST, PORT);
        logger.info("[InstallServer] 安装向导已启动: http://{}:{}", BIND_HOST, PORT);
    }

    public void stop() {
        if (app != null) {
            app.stop();
            logger.info("[InstallServer] 安装向导已停止");
        }
    }
}
