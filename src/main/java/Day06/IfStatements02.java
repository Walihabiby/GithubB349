package Day06;

import java.util.Scanner;

public class IfStatements02 {
    public static void main(String[] args) {

        // Example 3: Create a code that prints whether a number received from the user is odd or even.
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        /*

                %: Modulus
                - Modulus is here to give you the remainder of a division.
                For example,
                    - 4/2 = 2. This does not have any remainders. It would be 0.
                    - 5/2 = 2.5,  This DOES have a remainder. 2 goes into 5 for 2 times, and gives out a remainder of 1.

                With modulus, we can easily get this remainder, without any extra calculations.
                - 4%2 = 0
                - 5%2 = 1
                - 9%2 = 1


                else:
                    Else means ANY OTHER CONDITION other than the condition in if.
                        if (something){
                            ...
                        } else{
                            ...
                        }
                    If something is not true, then we go into else block, and execute that,
                    without thinking about any other condition.


         */
        if (n%2==0) {
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }

        /*
            Example 4: When you receive a number of a specific day from the user,
            write the code that prints the day name
            1==> Sunday, 2 ==> Monday, 3==> Tuesday, 4==> Wednesday, 5==> Thursday, 6==> Friday, 7 ==> Saturday
        */
        System.out.println("Enter a day (number):");
        int val = sc.nextInt();
        if (val == 1){
            System.out.println("Sunday");
        }else if (val == 2){
            System.out.println("Monday");
        }else if (val == 3){
            System.out.println("Tuesday");
        }else if (val == 4){
            System.out.println("Wednesday");
        }else if (val == 5){
            System.out.println("Thursday");
        }else if (val == 6){
            System.out.println("Friday");
        } else if (val == 7){
            System.out.println("Saturday");
        }else{
            System.out.println("Invalid Value");
        }

    }
}
