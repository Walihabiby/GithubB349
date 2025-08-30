package homeworks;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class HWDay17 {
    public static void main(String[] args) {

        /*

                HW: Modify the code to get the date from the user in a single line. // String

         */

        // Get input from the user
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the date (YYYY-MM-DD):");
        String date = input.nextLine(); // 2025-05-15

        // 1st: .split()
        //String[] arr = date.split("-");
        //int year = Integer.parseInt(arr[0]);
        //int month = Integer.parseInt(arr[1]);
        //int day = Integer.parseInt(arr[2]);

        // Create a date, from the input
        //LocalDate userDate = LocalDate.of(year, month, day);
        //System.out.println("Received Date: "+userDate);

        // 2nd: DateTimeFormatter
        DateTimeFormatter pattern = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        LocalDate userDate = LocalDate.parse(date, pattern);
        System.out.println(userDate);

        // If-Else (isBefore, etc.)
        if (userDate.isBefore(LocalDate.now())){
            System.out.println("You have entered an invalid date");
        }else{
            System.out.println("You can enter the time");
        }



    }
}
