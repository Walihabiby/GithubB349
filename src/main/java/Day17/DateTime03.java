package Day17;

import java.time.*;
import java.time.format.DateTimeFormatter;

public class DateTime03 {
    public static void main(String[] args) {

        LocalDate date1 = LocalDate.of(1990, 10, 5);
        System.out.println(date1);

        LocalDate date2 = LocalDate.of(1995, 11, 6);
        System.out.println(date2);


        // Period

        // To get the difference between two dates
        Period difference = Period.between(date1, date2);
        System.out.println(difference);

        // To get the details of difference
        int yearDiff = difference.getYears();
        int monthDiff = difference.getMonths();
        int dayDiff = difference.getDays();
        System.out.println("Years difference: "+ yearDiff);
        System.out.println("Months difference: "+ monthDiff);
        System.out.println("Days difference: "+ dayDiff);


        // LocalTime
        LocalTime currentTime = LocalTime.now(); // HH:mm:ss:ms
        System.out.println(currentTime); // 12:11:30.153698100

        // LocalTime Formatting
        /*

                HH : mm ==> 24h time format
                hh : mm ==> 12h time format (AM, PM not shown)
                hh : mm a ==> 12h time format (AM, PM shown)
                HH : mm : ss ==> See the seconds

                HH : MM ==> This won't work! So careful about the uppercase/lowercase letters.
                MM indicates months, while mm indicates minutes.

         */

        // Date Formatting
        /*

                dd-MM-yyyy => day - month - year
                MM ==> The value of the month
                MMM ==> Jan
                MMMM ==> January

         */

        // Time Formatting Example

        // Create a pattern
        DateTimeFormatter pattern = DateTimeFormatter.ofPattern("hh:mm");

        // Use this pattern (pattern object) to format (.format method) the time (currentTime object)
        String formattedTime = pattern.format(currentTime);
        System.out.println(formattedTime);


        // Date Formatting Example
        LocalDate currentDate = LocalDate.now();
        System.out.println(currentDate);
        DateTimeFormatter patternDate = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String formattedDate = patternDate.format(currentDate);
        System.out.println(formattedDate);


        // How to get the date of a specific zone
        LocalDate dateInTokyo = LocalDate.now(ZoneId.of("Asia/Tokyo"));
        System.out.println(dateInTokyo);

        // How to get the date of a specific zone
        LocalTime timeInTokyo = LocalTime.now(ZoneId.of("Asia/Tokyo"));
        System.out.println(timeInTokyo);


        System.out.println("-------------------------------------------");

        // Example for LocalDateTime
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println(currentDateTime);

        // Example for formatting LocalDateTime
        DateTimeFormatter patternDateTime = DateTimeFormatter.ofPattern("dd/MM/yyyy * HH:mm:ss");
        String formattedDateTime = patternDateTime.format(currentDateTime);
        System.out.println(formattedDateTime);


        System.out.println("--------------------------------------------------");
        // Extra
        // Get the zone IDs
        System.out.println(ZoneId.getAvailableZoneIds());

        // The official list
        // https://www.iana.org/time-zones


    }
}
