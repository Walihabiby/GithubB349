package exercises;

import java.util.Scanner;

public class Methods01 {
    public static void main(String[] args) {

        /*
                1. Create a method called greetUser(), we will get the name of the user, and print "Hello, user"
         */
        String user = "Alice";
        greetUser(user);


        /*
                2. Create a method called calculateSquareArea, we will get the value of a side, and return the area of the square.
         */
        int side = 4;
        int area =calculateSquareArea(side);
        System.out.println(area);

        /*
                3. Create a method called isEven, we will get an int value, and return a boolean about if it is even or not
         */
        int num = 11;
        System.out.println(isEven(num));

        boolean result = isEven(num);
        System.out.println(result);

    }

    // 1.
    public static void greetUser(String name){
        System.out.println("Hi, "+name);
    }

    // 2.
    public static int calculateSquareArea(int a){
        return a*a;
    }

    // 3.
    public static boolean isEven(int val){
        // 1st Way
        boolean isEven = val%2==0;

        return isEven;

        // 2nd Way
        /*
        if (val % 2 == 0) {
            return true;
        }
        else  {
            return false;
        }
         */

        /*
        if (isEven){
            return true;
        }else{
            return false;
        }
         */

    }

    public static boolean isEven1(int val){
        // Simpler
        /*
        boolean isEven = val%2==0;

        return isEven;
         */
        return val%2==0;
    }

}
