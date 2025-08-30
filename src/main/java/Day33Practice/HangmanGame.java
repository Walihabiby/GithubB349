package Day33Practice;

import java.util.Scanner;

public class HangmanGame {
    public static void main(String[] args) {

        /*

                HOMEWORK:

                        Create a txt file with words in it, line by line.

                        Get a random word from there, and put it in the word String here.

                        That makes the game ACTUALLY more unpredictable, even for you :)

         */


        String word = "generative";

        //char[] hidden = {'_', '_', '_', '_'};
        char[] hidden = new char[word.length()];
        for (int i=0; i<hidden.length; i++){
            hidden[i] = '_';
        }
        int tries = 5;
        Scanner sc = new Scanner(System.in);

        System.out.println("--------------------------------- Hangman Game ---------------------------------");

        while (tries > 0){

            System.out.print("Word: ");
            for (char c : hidden)
                System.out.print(c);

            //System.out.println();
            System.out.print("\nGuess the letter: ");
            char guess = sc.next().toLowerCase().charAt(0);

            boolean found = false;
            for (int i=0; i<word.length(); i++){

                if (word.charAt(i) == guess && hidden[i] == '_'){
                    hidden[i] = guess;
                    found = true;
                }

            }

            if (!found){
                tries--;
                System.out.println("Wrong guess! Tries left: "+tries);
            }

            if (String.valueOf(hidden).equals(word)){
                System.out.println("Congratulations! You won! Word is: "+word);
                return;
            }

        }

        System.out.println("\nGame over! You lost. Word was: "+word);


    }
}
