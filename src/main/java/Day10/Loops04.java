package Day10;

public class Loops04 {
    public static void main(String[] args) {

        /*

             *
            ***
           *****
          *******
         *********


         HINT & RECOMMENDATION: Write spaces and stars in different for loops

         */

        for (int i=1; i<=5; i++){

            // Spaces
            for (int j=i; j<5; j++){
                System.out.print(" ");
            }

            // Stars
            for (int k=1; k<=(i*2 -1); k++){
                System.out.print("*");
            }
            System.out.println();

        }

    }

}
