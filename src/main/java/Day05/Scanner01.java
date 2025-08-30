package Day05;

import java.util.Scanner;

public class Scanner01 {
    public static void main(String[] args) {

        // val: Reference
        Integer val;

        // Initialized num
        Integer num = 10;

        // Scanner
        /*

                If you want to make use of any data type, you have to initialize them.
                To be able to initialize these type of objects, you can say -> new {class}
                    Example: new Scanner()

                These can get parameters inside, that defines the things we will do -> new Scanner(System.in)
                    Example: new Car("Mazda", "1.6", 4);

                To be able to get input from the user, we use System.in as a parameter
                    -> new Scanner(System.in)

         */
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine(); // Gets a string, can get as many words as you want

        System.out.println("Enter your last name: ");
        String lastName = sc.next(); // Gets a string, can only get a single word

        // Get age, height,weight information and print it out as well
        System.out.println("age:");
        Byte age = sc.nextByte();

        System.out.println("height:");
        Double height = sc.nextDouble();

        System.out.println("weight:");
        Double weight = sc.nextDouble();


        System.out.println("Your name is "+name);
        System.out.println("Your last name is "+lastName);
        System.out.println("Your age is "+age);
        System.out.println("Your height is "+height);
        System.out.println("Your weight is "+weight);



    }
}
