package com.stemlink.tutor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Exercise2 {
    public static void main(String[] args) {
        // Test BookingValidator
        System.out.println("=== Testing BookingValidator ===");
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        System.out.println("Future time valid? " +
                BookingValidator.isValidBookingTime(futureTime));
        System.out.println("3 hours valid? " +
                BookingValidator.isValidDuration(3));
        System.out.println("5 hours valid? " +
                BookingValidator.isValidDuration(5));

        // Test FeeCalculator
        System.out.println("\n=== Testing FeeCalculator ===");
        System.out.println("Standard 2h: LKR " +
                FeeCalculator.calculateTotal("STANDARD", 2));
        System.out.println("Urgent 3h: LKR " +
                FeeCalculator.calculateTotal("URGENT", 3));

        // Test DateTimeFormatter
        System.out.println("\n=== Testing DateTimeFormatter ===");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Standard: " +
                DateTimeFormatterUtil.formatDateTime(now));
        System.out.println("Long: " +
                DateTimeFormatterUtil.formatDateLong(now));
        System.out.println("Time: " +
                DateTimeFormatterUtil.formatTime(now));
    }

}
class BookingValidator{
    public static boolean isValidBookingTime(LocalDateTime bookingTime){
        return bookingTime.isAfter(LocalDateTime.now());
    }

    public static boolean isValidDuration(int hours){
        return hours > 0 && hours <= 4;
    }

    public static boolean isSlotAvailable(
            LocalDateTime newStart,
            LocalDateTime newEnd,
            LocalDateTime existingStart,
            LocalDateTime existingEnd
    ){
        boolean overlap = newStart.isBefore(existingEnd) &&
                newEnd.isAfter(existingStart);
        return !overlap;
    }

}
class FeeCalculator{
    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    public static double calculateBaseFee(String bookingType, int hours){
        switch (bookingType.toUpperCase()){
            case "STANDARD":
                return STANDARD_RATE * hours;
            case "URGENT":
                return URGENT_RATE * hours;
            case "GROUP":
                return GROUP_RATE * hours;
            default:
                throw new IllegalArgumentException("Invalid booking type");
        }

    }

    public static double calculatePlatformFee(double baseFee){
       return baseFee * PLATFORM_FEE_PERCENTAGE;
    }

    public static double calculateTotal(String bookingType , int hours){
        double baseFee = calculateBaseFee(bookingType,hours);
        double platformFee = calculatePlatformFee(baseFee);

        return baseFee + platformFee;
    }
}
class DateTimeFormatterUtil{
        public static String formatDateTime(LocalDateTime dateTime){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            return dateTime.format(formatter);
        }

        public static String formatDateLong(LocalDateTime dateTime){
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("MMMM dd, yyyy");
            return dateTime.format(formatter);
        }

        public static String formatTime(LocalDateTime dateTime) {
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("h:mm a");
            return dateTime.format(formatter);

        }
}


