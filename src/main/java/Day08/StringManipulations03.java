package Day08;

import java.util.Scanner;

public class StringManipulations03 {
    public static void main(String[] args) {

        // trim: Removes spaces from front and back
        String fullName = "    John Well    ";

        String trimmedName = fullName.trim();

        System.out.println(fullName);
        System.out.println(trimmedName);

        // Exercise: Get the first character, and print it to the console
        fullName = "john well";
        char name = fullName.charAt(0);
        System.out.println(name);

        // Exercise: Make a string upper case
        String upperCaseName = fullName.toUpperCase();
        System.out.println(upperCaseName);

        // Exercise: Get the last name from String fullName
        // john well
        String lastName = fullName.split(" ")[1]; // "john", "well"
        System.out.println(lastName);

        //Example 3: We will have an email. Get the domain name of this email.
        String email = "ab.cd@gmail.com"; // gmail


        // Hard Coding
        String domain = email.substring(5, 10);
        System.out.println(domain);


        // Get the index of @
        int index = email.indexOf("@");
        System.out.println(index);


        // Dynamic: Homework! :)
        // ....@gmail.com

        int beginIndex = email.indexOf("@")+1; // g
        //int endIndex = email.indexOf("."); // .
        int endIndex = email.lastIndexOf("."); // .
        String domainName = email.substring(beginIndex, endIndex);
        // email.substring(5, 10);

        System.out.println(domainName);


    }
}
