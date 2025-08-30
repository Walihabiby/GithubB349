package Day11;

import java.util.Scanner;

public class WhileLoops01 {
    public static void main(String[] args) {

        /*

                While whatever is written inside the parenthesis is true, do ...

                while (condition){
                    ...
                }

         */

        // For vs While Loop
        for (int i=1; i<7; i++)
            System.out.println(i);

        int a = 1;
        while (a < 7){
            System.out.println(a);
            a++;
        }


        // While
        /*

                1. Choose this
                2. Choose that
                3. This


                User types 4,
                We print --> Wrong input, choose again!

                1. Choose this
                2. Choose that
                3. This

         */
        Scanner sc = new Scanner(System.in);

        boolean isDecisionValid = false;

        while(!isDecisionValid){
            System.out.println("1. Walk straight");
            System.out.println("2. Climb the mountain");
            System.out.println("3. Go into the cave");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Great choice. Walking straight.");
                    isDecisionValid = true;
                    break;
                case 2:
                    System.out.println("That will be difficult, hope you're ready.");
                    isDecisionValid = true;
                    break;
                case 3:
                    System.out.println("Did you bring a flashlight with you?");
                    isDecisionValid = true;
                    break;
                default:
                    System.out.println("Wrong choice. Try again.");
                    break;
            }
        }


        System.out.println("-----------------------------------");
        while(true){
            System.out.println(1);
            break;
        }



    }
}
