package Day11;

import java.util.Scanner;

public class DoWhileLoops01 {
    public static void main(String[] args) {

        /*

                do{
                    ...
                }
                while (condition)

         */

        int a = 1;
        while (a<0){
            System.out.println("Hello");
        }

        do{
            System.out.println("Hello");
        }while(a<0);

        /*

        Example 1:
           Valid Username="admin" and Password="pwd123".
           Get the username and password from the user.
           If the username and password is correct, print
                "Welcome to your account!" to the console.

           If the username or password is incorrect, prompt
                "Enter your username and password" 3 tries left.

           If the username or password is entered incorrectly for the 4th time,
                complete the process with the message "Your account is blocked".
         */

        int counter = 3;
        Scanner sc = new Scanner(System.in);

        do{

            if (counter == 0){
                System.out.println("Your account is blocked.");
                break;
            }

            System.out.println("Enter your username: ");
            String username = sc.next();

            System.out.println("Enter your password: ");
            String password = sc.next();

            if (username.equals("admin") && password.equals("pwd123")){
                System.out.println("You have successfully logged in!");
                break;
            }else{
                counter--;
                System.out.println("Wrong information! "+counter+" tries left.");
            }

        }while(true);


    }
}
