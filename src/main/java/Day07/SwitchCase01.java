package Day07;

import java.util.Scanner;

public class SwitchCase01 {
    public static void main(String[] args) {

        /*

            Switches can get any type of data you want.
            And you can compare it.

            break:
                will basically stop the switch right there, if not written,
              switch will keep doing other cases as well (without checking for the rest of
              the conditions)
              You can give it a try by yourself :)

            default:
                If user enters anything other than our expected conditions,
              default will be executed. (We are handling any unexpected inputs)

                int value = 5;

                switch (value){

                    case 1:
                        ...
                        break;
                    case 2:
                        ...
                        break;
                    case 3:
                        ...
                        break;
                    case 4:
                        ...
                        break;
                    case 5:
                        ...
                        break;
                    case 6:
                        ...
                        break;
                    default:
                        ...


                }

         */

        int input = 2;


        switch(input){
            case 1:
                System.out.println("Sunday");
                break;
            case 2:
                System.out.println("Monday");
                break;
            case 3:
                System.out.println("Tuesday");
                break;
            case 4:
                System.out.println("Wednesday");
                break;
            case 5:
                System.out.println("Thursday");
                break;
            case 6:
                System.out.println("Friday");
                break;
            case 7:
                System.out.println("Saturday");
                break;
        }


        String day = "Tuesday";

        switch(day){
            case "Sunday":
                System.out.println(1);
                break;
            case "Monday":
                System.out.println(2);
                break;
            case "Tuesday":
                System.out.println(3);
                break;
            case "Wednesday":
                System.out.println(4);
                break;
            case "Thursday":
                System.out.println(5);
                break;
            case "Friday":
                System.out.println(6);
                break;
            case "Saturday":
                System.out.println(7);
                break;
        }


        // Example: A text based game
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome, traveler. Choose your path!");
        System.out.println("1. Walk straight");
        System.out.println("2. Climb the mountain");
        System.out.println("3. Go into the cave");

        int choice = sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("Great choice. Walking straight.");
                break;
            case 2:
                System.out.println("That will be difficult, hope you're ready.");
                break;
            case 3:
                System.out.println("Did you bring a flashlight with you?");
                break;
            default:
                System.out.println("Wrong choice. Traveler. Go into the cave");
        }


        // Example 3
        System.out.println("Enter a month (number):");
        int month = sc.nextInt();

        switch (month) {
            case 12, 1, 2 -> System.out.println("You have chosen the season of:  Winter");
            case 3, 4, 5 -> System.out.println("You have chosen the season of:  Spring");
            case 6, 7, 8 -> System.out.println("You have chosen the season of: Summer");
            case 9, 10, 11 -> System.out.println("You have chosen the season of:  Autumn");
            default -> System.out.println("Invalid");
        }

        /*
        switch (month){
            case 12:
                System.out.println("Winter");
                break;
            case 1:
                System.out.println("Winter");
                break;
            case 2:
                System.out.println("Winter");
                break;
            case 3:
                System.out.println("Spring");
                break;
            case 4:
                System.out.println("Spring");
                break;
            case 5:
                System.out.println("Spring");
                break;
            case 6:
                System.out.println("Summer");
                break;
            case 7:
                System.out.println("Summer");
                break;
            case 8:
                System.out.println("Summer");
                break;
        }
         */

        // Example 4
        System.out.println("Enter a month (number):");
        int month1 = sc.nextInt();

         String season = switch (month1) {
            case 12, 1, 2 -> "Winter";
            case 3, 4, 5 -> "Spring";
            case 6, 7, 8 -> "Summer";
            case 9, 10, 11 -> "Autumn";
            default -> "Invalid";
        };

        System.out.println("You have chosen the season of: "+season);



    }
}
