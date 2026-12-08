package com.tfp.config;

import java.io.InputStream;
import java.util.Properties;

public final class Config {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = Config.class.getResourceAsStream("/config.properties")) {
            if (in != null) PROPS.load(in);
        } catch (Exception e) {
            throw new IllegalStateException("Cannot read config.properties", e);
        }
    }

    private Config() {}

    private static volatile String runtimeBaseUrl;

    public static String baseUrl() {
        String runtime = runtimeBaseUrl;
        return runtime != null ? runtime : strip(env("BASE_URL", PROPS.getProperty("base.url")));
    }

    public static void setBaseUrl(String url) {
        runtimeBaseUrl = url == null ? null : strip(url);
    }

    public static boolean useDemo() {
        return Boolean.parseBoolean(env("USE_DEMO", PROPS.getProperty("use.demo", "true")));
    }

    public static String demoUrl() {
        return env("DEMO_URL", PROPS.getProperty("demo.url", "https://demo.odoo.com"));
    }

    public static String db() {
        return env("DB_NAME", PROPS.getProperty("db.name", ""));
    }

    public static String dbQuery() {
        String d = db();
        return (d == null || d.isBlank()) ? "" : "?db=" + d;
    }

    public static String user() {
        return env("TEST_USER", PROPS.getProperty("test.user"));
    }

    public static String password() {
        return env("TEST_PASSWORD", PROPS.getProperty("test.password"));
    }

    public static String adminUser() {
        return env("ADMIN_USER", PROPS.getProperty("admin.user"));
    }

    public static String adminPassword() {
        return env("ADMIN_PASSWORD", PROPS.getProperty("admin.password"));
    }

    private static String env(String name, String fallback) {
        String v = System.getenv(name);
        return (v == null || v.isBlank()) ? fallback : v;
    }

    private static String strip(String url) {
        return url.endsWith("/") ? url.substring(0, url.length() - 1) : url;
    }
}
