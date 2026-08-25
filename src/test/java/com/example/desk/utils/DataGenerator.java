package com.example.desk.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class DataGenerator {
    private DataGenerator() {
    }

    public static String uniqueEmail() {
        return "test_" + timestamp() + "_" + shortUuid() + "@example.com";
    }

    public static String password() {
        return "TestPass1!";
    }

    public static String adTitle() {
        return "Тестовое объявление " + timestamp();
    }

    public static String adDescription() {
        return "Описание тестового объявления. UUID: " + UUID.randomUUID();
    }

    public static String price() {
        return String.valueOf(100 + (int) (Math.random() * 900));
    }

    private static String timestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
    }

    private static String shortUuid() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}