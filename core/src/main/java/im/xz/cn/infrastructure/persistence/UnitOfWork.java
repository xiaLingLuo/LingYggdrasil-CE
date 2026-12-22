/*
 * LingYggdrasil - A modern Minecraft skin/cape hosting and Yggdrasil API system
 * Copyright (C) 2026 XIAZHIRUI HUANG
 *
 * SPDX-License-Identifier: LicenseRef-AGPL-3.0-only-NC-X-1.0
 * Licensed under the AGPL-3.0-only-NC-X-1.0. See LICENSE for full terms.
 */
package im.xz.cn.infrastructure.persistence;

import im.xz.cn.database.DatabaseManager;

import java.sql.Connection;
import java.sql.SQLException;


public final class UnitOfWork {

    private static final ThreadLocal<Connection> CURRENT = new ThreadLocal<>();

    private final DatabaseManager databaseManager;

    public UnitOfWork(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    @FunctionalInterface
    public interface Work<T> {
        T apply(Connection connection) throws Exception;
    }

    
    public <T> T execute(Work<T> work) {
        Connection joined = CURRENT.get();
        if (joined != null) {
            try {
                return work.apply(joined);
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e) {
                throw new WorkFailedException(e, true);
            }
        }

        try (Connection connection = databaseManager.getConnection()) {
            boolean previousAutoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);
            CURRENT.set(connection);
            try {
                T result = work.apply(connection);
                connection.commit();
                return result;
            } catch (Exception e) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                if (e instanceof RuntimeException runtimeException) {
                    throw runtimeException;
                }
                throw new WorkFailedException(e, false);
            } finally {
                CURRENT.remove();
                try {
                    connection.setAutoCommit(previousAutoCommit);
                } catch (SQLException ignored) {
                    
                }
            }
        } catch (SQLException e) {
            throw new WorkFailedException(e, false);
        }
    }

    
    public static Connection currentConnection() {
        return CURRENT.get();
    }

    public static boolean inTransaction() {
        return CURRENT.get() != null;
    }

    
    public static final class WorkFailedException extends RuntimeException {
        private final boolean nested;

        WorkFailedException(Throwable cause, boolean nested) {
            super(cause.getMessage(), cause);
            this.nested = nested;
        }

        public boolean nested() {
            return nested;
        }
    }
}
