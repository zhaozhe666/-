package com.jiankang.util;

public final class NumberUtil {
    private NumberUtil() {
    }

    public static Integer parseInt(String value, Integer defaultValue) {
        try {
            return StringUtil.isBlank(value) ? defaultValue : Integer.valueOf(value.trim());
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }

    public static Double parseDouble(String value, Double defaultValue) {
        try {
            return StringUtil.isBlank(value) ? defaultValue : Double.valueOf(value.trim());
        } catch (NumberFormatException ex) {
            return defaultValue;
        }
    }
}