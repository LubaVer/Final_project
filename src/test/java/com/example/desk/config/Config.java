package com.example.desk.config;

public final class Config {
    private Config() {
    }

    public static final String BASE_URL = "https://qa-desk.education-services.ru";

    public static final String BROWSER = System.getProperty("browser", "chrome");
    public static final boolean HEADLESS = Boolean.parseBoolean(System.getProperty("headless", "false"));
    public static final int TIMEOUT_MS = Integer.parseInt(System.getProperty("timeout", "10000"));
}