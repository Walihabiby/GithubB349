package Day10;

public class Loops03 {
    public static void main(String[] args) {

        /*

            Exercise 1: Draw the following figure using for-loop.

            *
            * *
            * * *
            * * * *

        */

        // This prints it in reverse, correct one is at the bottom of the page

        for (int i = 1; i<=4; i++) {  // i--> considered as no. of raws
            System.out.println();
            for (int j = 1; j <= 5 - i; j++) {// j--> considered as no. of columns
                System.out.print("* ");
            }
        }
        System.out.println("\n---------------------------------------------");

        // Correct one
        for (int i = 1; i <= 4; i++) { // rows
            for (int j = 1; j <= i; j++) { // stars per row
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
