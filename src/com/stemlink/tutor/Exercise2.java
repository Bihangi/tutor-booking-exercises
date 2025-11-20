package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.time.format.DateTimeFormatter;

public class Exercise2 {
    public static void main(String[] args) {
        System.out.println("=== Testing BookingValidator ===");
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        System.out.println("Future time valid? " + BookingValidator.isValidBookingTime(futureTime));
        System.out.println("3 hours valid? " + BookingValidator.isValidDuration(3));
        System.out.println("5 hours valid? " + BookingValidator.isValidDuration(5));

        System.out.println("\n=== Testing FeeCalculator ===");
        System.out.println("Standard 2h: LKR " + FeeCalculator.calculateTotal("STANDARD", 2));
        System.out.println("Urgent 3h: LKR " + FeeCalculator.calculateTotal("URGENT", 3));

        System.out.println("\n=== Testing DateTimeFormatter ===");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Standard: " + DateTimeFormatterUtil.formatDateTime(now));
        System.out.println("Long: " + DateTimeFormatterUtil.formatDateLong(now));
        System.out.println("Time: " + DateTimeFormatterUtil.formatTime(now));
    }
}

/** BookingValidator utility*/
class BookingValidator {
    private BookingValidator() {} // prevent instantiation

    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime != null && bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours) {
        return hours >= 1 && hours <= 4;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd) {
        Objects.requireNonNull(newStart);
        Objects.requireNonNull(newEnd);
        Objects.requireNonNull(existingStart);
        Objects.requireNonNull(existingEnd);
        // overlap if newStart < existingEnd AND newEnd > existingStart
        return !(newStart.isBefore(existingEnd) && newEnd.isAfter(existingStart));
    }
}

/** FeeCalculator utility */
class FeeCalculator {
    private FeeCalculator() {}

    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    public static double calculateBaseFee(String bookingType, int hours) {
        if (bookingType == null) bookingType = "STANDARD";
        switch (bookingType.toUpperCase()) {
            case "URGENT":
                return URGENT_RATE * hours;
            case "GROUP":
                return GROUP_RATE * hours;
            case "STANDARD":
            default:
                return STANDARD_RATE * hours;
        }
    }

    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PLATFORM_FEE_PERCENTAGE;
    }

    public static double calculateTotal(String bookingType, int hours) {
        double base = calculateBaseFee(bookingType, hours);
        return base + calculatePlatformFee(base);
    }
}

/** DateTimeFormatterUtil */
class DateTimeFormatterUtil {
    private DateTimeFormatterUtil() {}

    public static String formatDateTime(LocalDateTime dateTime) {
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateTime.format(fmt);
    }

    public static String formatDateLong(LocalDateTime dateTime) {
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("MMMM d, yyyy");
        return dateTime.format(fmt);
    }

    public static String formatTime(LocalDateTime dateTime) {
        java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("h:mm a");
        return dateTime.format(fmt);
    }
}
