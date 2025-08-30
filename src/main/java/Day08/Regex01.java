package Day08;

public class Regex01 {
    public static void main(String[] args) {

        /*
        Regex (Regular Expressions):
            Used to capture a group of data

            1) All digits ==> [0-9]
            2) All lowercase letters ==> [a-z]
            3) All uppercase letters ==> [A-Z]
            4) All lowercase and uppercase letters ==> [a-zA-Z]
            5) All letters and digits ==> [a-zA-Z0-9]
            6) All punctuation marks ==> \\p{Punct}
            7) All vowels ==> [aeiouAEIOU]
               All a, x, y letters ==> [axy]
                All lowercase and uppercase letters from 'a' to 'g':[A-Ga-g]
            8) Excluding all lowercase letters: ==> [^a-z]
            9) Excluding all letters ==> [^a-zA-Z]

        This part does not use [] brackets.
        Capital letters indicate a negative meaning:
            Only the space character: \\s
            Except for space characters: \\S
            Only digits: \\d (derived from "digit")
            Except for digits: \\D
        */

        String s = "This is the code to enter the room: 1234";

        //Example 1: Convert all digits (0, 1, 2, 3, 4, 5, 6, 7, 8, 9) in String s to "*"

        // BAD WAY
        String s1 = s.replace("1", "*");
        String s2 = s.replace("2", "*");
        String s3 = s.replace("3", "*");
        String s4 = s.replace("4", "*");
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        System.out.println(s4);

        // GOOD WAY
        String s5 = s.replaceAll("[0-9]", "*");
        System.out.println(s5);


        //Example 2: Find the number of digits in String "s", delete anything else
        String s6 = s.replaceAll("[^0-9]", "");
        System.out.println(s6);

        System.out.println(s6.length());


    }
}
