package Day09;

public class Loops02 {
    public static void main(String[] args) {

        /*

                continue: Will make the for loop skip to the next iteration

         */

        char a = 'C'; // 67
        System.out.println(a+1);

        // Example 1: Write the code that does not print lowercase letters in a given String to the console
        String str = "pWd123?aBC"; // W123?BC
        for (int i=0; i<str.length(); i++){
            char ch = str.charAt(i);

            if (ch >= 'a' && ch <= 'z'){
                continue;
            }

            System.out.print(ch);
        }

        System.out.println();
        System.out.println("-----------------------------------------");
        // Example 2: Write the code that reverses a given String
        String name = "John Will"; // lliW nhoJ

        String reversed = "";

        for (int i=name.length()-1; i>=0; i--){
            System.out.print(name.charAt(i));

            //String reversed = "";

            reversed = reversed + name.charAt(i);
        }

        System.out.println(); // To go to the next line

        System.out.println(reversed);

        // Example 4: Write the multiplication of all int's from 10 to 7 to the console
        int multiplication = 1;

        for (int i = 10; i >= 7; i--) {
            multiplication *= i;
        }

        System.out.println("Multiplication from 10 to 7 is: " + multiplication);

        // Example 5:  Create the code that prints the following figure to the console.
        /*

                 X X X X X
                 X X X X X
                 X X X X X

         */

        for (int i=0; i<3; i++){
            for (int j=0; j<5; j++){
                System.out.print("X ");
            }
            System.out.println();
        }



    }


}
