package Day05;

import java.util.Scanner;

public class IfStatements01 {
    public static void main(String[] args) {

        // If Statement
        /*

                if (statement){
                    Whatever you want to do
                }

         */
        if (3 < 5){
            System.out.println("IT IS!");
        }

        if (7 == 4+3){
            System.out.println("Yes");
        }

        // Example 1: If the number is between 0 (included) and 10 (excluded), print "Number" on the screen.
        int number = 5;

        if (number >= 0 && number < 10){
            System.out.println( "Number: " + number);
        }

        // Example 2: If the number is three digits, print "The number is three digits" on the screen.
        if (number > 99 && number < 1000){
            System.out.println("The number is three digits");
        }

    }
}
