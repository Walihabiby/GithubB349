package Day08;

import java.util.Scanner;

public class StringManipulations02 {
    public static void main(String[] args) {

        /*

            Example 1: Check the password entered by the user according to the following rules.

            i) At least 8 characters
            ii) Space character should not be in password
            iii) At least one capital letter
            iv) At least one lowercase letter
            v) At least one number

        */

        Scanner sc = new Scanner(System.in);

        System.out.println("Please enter your password: ");
        String password = sc.nextLine();

        // At least 8 characters
        boolean lengthValid = password.length() > 7;

        // Space character should not be in password
        boolean spaceValid = !password.contains(" ");

        // At least one capital letter
        boolean upperCaseValid = password.replaceAll("[^A-Z]","").length()>0;

        // At least one lowercase letter
        boolean lowerCaseValid = password.replaceAll("[^a-z]", "").length()>0;

        // At least one number
        boolean numberValid = password.replaceAll("[^0-9]", "").length()>0;

        // 1st
        if (lengthValid && spaceValid && upperCaseValid && lowerCaseValid && numberValid){
            System.out.println("Your password is valid");
        }else{
            System.out.println("Your password is invalid");
        }

        // 2nd
        boolean isValid = lengthValid && spaceValid && upperCaseValid && lowerCaseValid && numberValid;

        if (isValid){
            System.out.println("Your password is valid");
        }else{
            System.out.println("Your password is invalid");
        }

    }
}
