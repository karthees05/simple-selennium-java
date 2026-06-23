package com.example.config;

public enum Browser {
    CHROME,
    FIREFOX;

    public static Browser fromProperty(String value) {
        if (value == null || value.isBlank()) {
            return CHROME;
        }

        return Browser.valueOf(value.trim().toUpperCase());
    }
}
