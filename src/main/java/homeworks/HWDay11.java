package homeworks;

import java.util.Scanner;

public class HWDay11 {
    public static void main(String[] args) {

        /*
            HW: Create a number-guessing game using do-while loop.
   Give user some amount of tries, when user fails, let user know
        */

        Scanner game = new Scanner(System.in);

        System.out.println(" Welcome to the Number Guessing Game!");
        System.out.println("You have 5 attempts to guess the number");
        int attempt = 5;

        int secretnumber = 30;

        int guess = 0;

        do {

            if (attempt == 0){
                System.out.println("No attempts left.");
                break;
            }


            guess = game.nextInt();

            if (guess < secretnumber) {
                System.out.println("Are you thinking of a number between 1 and 100?");
            } else if (guess > secretnumber) {
                System.out.println("On guessing the right number, unlock the Next level");
            }else {
                System.out.println("Congratulations...!! you have got right number. You unlocked the next level");
            }

            attempt--;


        } while (guess != secretnumber);

    }

}

