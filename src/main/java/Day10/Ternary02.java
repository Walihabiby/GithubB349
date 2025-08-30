package Day10;

public class Ternary02 {
    public static void main(String[] args) {

        /*
        Example 2:
            If the signs of two numbers are the same, multiply these numbers,
            if the signs are different
            print the message "I cannot multiply numbers with different signs".

            Do it in if-else

        a = 5
        b = 4
        --> 20

        a = -5
        b = -4
        --> 20

        a = 5
        b = -4
        --> "I cannot multiply numbers with different signs"
         */

        int a = -5;
        int b= 4;

        // 1st
        if ((a > 0 && b > 0) || (a < 0 && b < 0)) {
            int result = a * b;
            System.out.println("Result: " + result);
        } else {
            System.out.println("I cannot multiply numbers with different signs.");
        }

        // 2nd
        if (a > 0 && b > 0) {
            System.out.println(a * b);
        } else if (a < 0 && b < 0) {
            System.out.println(a * b);
        }else {
            System.out.println("I cannot multiply numbers with different signs.");
        }


        // Ternary version of it
        Object result = ((a > 0 && b> 0) || (a < 0 && b < 0)) ? (a*b) : "I cannot multiply numbers with different signs.";
        System.out.println(result);


    }

}
