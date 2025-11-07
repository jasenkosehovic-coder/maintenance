package com.itteam.camo.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GeneralHelper {
    private GeneralHelper() {
        throw new IllegalStateException("Utility class");
    }

    public static String trimString(String word) {
        if (word != null && !word.isEmpty()) {
            return word.trim();
        }
        return "";
    }

    public static boolean isDateAfterCurrentDate(String dateToCheck, int year, String formatter) {
        LocalDate currentDate = LocalDate.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern(formatter);
        LocalDate targetDate;
        if (!dateToCheck.endsWith(".")) {
            targetDate = LocalDate.parse(dateToCheck + "." + year, f);
        } else {
            targetDate = LocalDate.parse(dateToCheck + year, f);
        }
        return currentDate.isAfter(targetDate);
    }

    public static boolean isDateInRange(LocalDate date, LocalDate dateFrom, LocalDate dateTo) {
        if (dateFrom == null || dateTo == null)
            return false;
        return (date.isAfter(dateFrom) || date.isEqual(dateFrom))
                && (date.isBefore(dateTo) || date.isEqual(dateTo));
    }

    public static int convertToBytes(String size) {
        size = size.trim().toUpperCase();

        if (size.endsWith("KB")) {
            return Integer.parseInt(size.replace("KB", "").trim()) * 1024;
        } else if (size.endsWith("MB")) {
            return Integer.parseInt(size.replace("MB", "").trim()) * 1024 * 1024;
        } else if (size.endsWith("GB")) {
            return Integer.parseInt(size.replace("GB", "").trim()) * 1024 * 1024 * 1024;
        } else if (size.endsWith("B")) {
            return Integer.parseInt(size.replace("B", "").trim());
        } else {
            throw new IllegalArgumentException("Unknown size format: " + size);
        }
    }
}