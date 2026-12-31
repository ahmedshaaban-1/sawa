package com.sawa.server.db;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class Database {
    private static final HikariDataSource dataSource;

    static {
        try (Reader reader = Files.newBufferedReader(Path.of(".env"))) {
            Properties env = new Properties();
            env.load(reader);

            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(requiredField(env, "DB_URL"));
            config.setUsername(requiredField(env, "DB_USERNAME"));
            config.setPassword(requiredField(env, "DB_PASSWORD"));

            config.setMaximumPoolSize(10);
            config.setMinimumIdle(2);
            config.setConnectionTimeout(30_000);
            config.addDataSourceProperty("tcpKeepAlive", "true");

            dataSource = new HikariDataSource(config);
        } catch (IOException e) {
            throw new ExceptionInInitializerError("Failed to initialize database connection pool");
        }
    }

    public static DataSource getDataSource() {
        return dataSource;
    }

    public static void close() {
        dataSource.close();
    }

    private static String requiredField(Properties properties, String key) {
        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing required database configuration: " + key);
        }

        return value;
    }
}
