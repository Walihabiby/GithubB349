package Day32Practice;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Practice1 {
    public static void main(String[] args) {

        /*

                Create a POJO class called "Course", which holds
                    - season
                    - courseName
                    - averageScore
                    - numberOfStudents

         */
        // See Course.java

        /*

                Create a program that asks the user to enter a day of the week (as a number 1-7).
                    - Return either Weekday, Weekend or Invalid Day
                    - Use scanner for inputs
                    - Handle wrong inputs (try-catch)

         */
        Scanner sc = new Scanner(System.in);
        while (true){

            try {
                System.out.println("Enter a day: ");
                int day = sc.nextInt();

                switch (day){
                    case 1,2,3,4,5 -> System.out.println("Weekday");
                    case 6,7 -> System.out.println("Weekend");
                    default -> System.out.println("Invalid Day");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid Day");
                sc.next();
            }


            // SEVERAL OTHER WAYS
            /*
            String result = switch (day){
                case 1,2,3,4,5 -> "Weekday";
                case 6,7 -> "Weekend";
                default -> "Invalid Day";
            };
            System.out.println(result);
             */

            /*
            if (day >= 1 && day <= 5) {
                System.out.println("Weekday");
            } else if (day == 6 || day == 7) {
                System.out.println("Weekend");
            } else {
                System.out.println("Invalid Day");
            }
             */
            /*
            switch (day){
                case 1:
                    System.out.println("Weekday");
                    break;
                case 2: System.out.println("Weekday");
                    break;
                case 3: System.out.println("Weekday");
                    break;
                case 4: System.out.println("Weekday");
                    break;
                case 5: System.out.println("Weekday");
                    break;
                case 6: System.out.println("Weekend");
                    break;
                case 7: System.out.println("Weekend");
                    break;
                default: System.out.println("Invalid Day");
                    break;
            }
             */

        }

    }
}
