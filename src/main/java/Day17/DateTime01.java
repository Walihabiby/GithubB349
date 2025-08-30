package Day17;

import java.time.LocalDate;

public class DateTime01 {
    public static void main(String[] args) {

        // To get the current date
        LocalDate today = LocalDate.now();
        System.out.println(today); // 2025-05-27

        // To get the details of a created date object
        System.out.println("Month: "+today.getMonth());
        System.out.println("Month: "+today.getMonthValue());

        System.out.println("Year: "+today.getYear());
        System.out.println("Day of Year: "+today.getDayOfYear());
        System.out.println("Day of Month: "+today.getDayOfMonth());
        System.out.println("Day of Week: "+today.getDayOfWeek());

        // To add years to a date object
        LocalDate expirationDate = today.plusYears(1); // 2026-05-27
        System.out.println(expirationDate);

        // To subtract years from a date object
        LocalDate date = today.minusYears(2); // 2023-05-27
        System.out.println(date);

    }
}
