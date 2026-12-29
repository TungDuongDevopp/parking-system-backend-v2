package com.parkingsystem.common.util;

import org.apache.commons.text.WordUtils;

import java.util.Locale;
import java.util.regex.Pattern;

public final class StringUtils {

    private static final Locale VI_LOCALE = Locale.forLanguageTag("vi-VN");
    private static final Pattern MULTI_WHITESPACE = Pattern.compile("(?U)\\s+");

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

    public static String normalizeSpaces(String value) {
        if (value == null) {
            return null;
        }
        String stripped = value.strip();
        return stripped.isEmpty() ? "" : MULTI_WHITESPACE.matcher(stripped).replaceAll(" ");
    }

    public static String normalizeSpacesToNull(String value) {
        String normalized = normalizeSpaces(value);
        return (normalized == null || normalized.isEmpty()) ? null : normalized;
    }

    public static String normalizeLower(String value) {
        return value == null ? null : value.strip().toLowerCase(Locale.ROOT);
    }

    public static String normalizeUpper(String value) {
        return value == null ? null : value.strip().toUpperCase(Locale.ROOT);
    }

    public static String normalizeFullName(String value) {
        String normalized = normalizeSpacesToNull(value);
        if (normalized == null) {
            return null;
        }
        return WordUtils.capitalizeFully(normalized.toLowerCase(VI_LOCALE));
    }
}
