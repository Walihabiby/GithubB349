package Day17;

import java.time.LocalDate;
import java.util.Scanner;

public class DateTime02 {
    public static void main(String[] args) {

        // To create a specific date object
        LocalDate date1 = LocalDate.of(1990, 10, 5);
        System.out.println(date1);

        LocalDate date2 = LocalDate.of(1995, 11, 6);
        System.out.println(date2);

        boolean isDateAfter = date1.isAfter(date2);
        System.out.println(isDateAfter);

        boolean isDateBefore = date1.isBefore(date2);
        System.out.println(isDateBefore);

        boolean isDateEqual = date1.isEqual(date2);
        System.out.println(isDateEqual);

        /*
                Example 1: Get the date info from the user.

                If the date you have received from the user is in the past,
                give the message "You have entered an invalid date".

                If the date you have received from the user is in the future, say "You can enter the time".
         */

        // Get input from the user
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the Year: ");
        int year = input.nextInt();

        System.out.println("Enter the Month: ");
        int month = input.nextInt();

        System.out.println("Enter the Day: ");
        int day = input.nextInt();

        // Create a date, from the input
        LocalDate userDate = LocalDate.of(year, month, day);
        System.out.println(userDate);

        // If-Else (isBefore, etc.)
        if (userDate.isBefore(LocalDate.now())){
            System.out.println("You have entered an invalid date");
        }else{
            System.out.println("You can enter the time");
        }

        /*

                HW: Modify the above code to get the date from the user in a single line. // String

         */



    }
}
