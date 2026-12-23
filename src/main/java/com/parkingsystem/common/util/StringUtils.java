package com.parkingsystem.common.util;

import org.apache.commons.text.WordUtils;

import java.util.Locale;

public final class StringUtils {

    private static final Locale VI_LOCALE = Locale.forLanguageTag("vi-VN");

    private StringUtils() {
    }

    public static String trim(String value) {
        return value == null ? null : value.strip();
    }

    public static String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String stripped = value.strip();
        return stripped.isEmpty() ? null : stripped;
    }

    public static String normalizeLower(String value) {
        return value == null ? null : value.strip().toLowerCase(Locale.ROOT);
    }

    public static String normalizeUpper(String value) {
        return value == null ? null : value.strip().toUpperCase(Locale.ROOT);
    }

    public static String normalizeFullName(String value) {
        String stripped = trimToNull(value);
        if (stripped == null) {
            return null;
        }
        String cleaned = stripped.replaceAll("(?U)\\s+", " ").toLowerCase(VI_LOCALE);
        return WordUtils.capitalizeFully(cleaned);
    }
}
