package Day07;

public class StringManipulations {
    public static void main(String[] args) {
        /*

                index: Starts counting from 0.
                    -> 0, 1, 2, 3, 4, 5, ...

               - s.length(): Gives you the length of a String (counting from 1).
                    s.length()-1: Gives you the last index of a String.

                - s.charAt(i): Gives you the character at index i, in the String.

                - s.substring(a, b): Gives you the String starting from a, till b (b not included).
                - s.substring(a): Gives you the String starting from a, till the end.

                - s.contains(a): Tells you if your String ever contains the string a.
                - s.startsWith(a): Tells you if your String starts with the string a.
                - s.endsWith(a): Tells you if your String ends with the string a.

                - s.replace(a, b): Replaces the text a, with text b in String s.
                - s.replaceFirst(a, b): Replaces the text a, with text b only once,
                    for the first encounter in String s.
         */
        String s = "Hi there.";

        //Example 1: Find the number of characters used in String "s".
        int len = s.length();
        System.out.println(len);

        //Example 2: Get the characters in the first and last index of String "s".
        // H
        char firstChar = s.charAt(0);
        System.out.println(firstChar);

        // .
        //char lastChar = s.charAt(9); // This is hard-coding. Not recommended!

        char lastChar = s.charAt(len-1); // This is dynamic-coding. Works with all conditions!
        System.out.println(lastChar);


        //Example 3: Get the first 4 characters of the string "s".
        // Hi t
        String sub1 = s.substring(0, 4); // 0, 1, 2, 3.
        System.out.println(sub1);

        // Example 4: Get the word "there" in String s
        // Hi there.
        System.out.println(s.substring(3, 8)); // "there"


        // Example 5: Get the String after the index 4
        String sub3 = s.substring(4);
        System.out.println(sub3);


        // Example 6: Check if the word "Hi" exists in the String "s".
        boolean doesContain = s.contains("Hi");
        System.out.println(doesContain);

        // Example 7: Check if the string "s" starts with a certain letter.
        // Hi there.
        boolean doesStartWith = s.startsWith("Hi");
        System.out.println(doesStartWith);

        // Example 8: Check if the string "s" ends with "."
        boolean doesEndWith = s.endsWith(".");
        System.out.println(doesEndWith);


        s = "Hey there, how are you? Hey";
        // Example 9: Replace Hey word with Hi in String s.
        String s1 = s.replace("Hey", "Hi");
        System.out.println(s1);

        // Example 10: Replace only the first Hey word with Hi in String s.
        String s2 = s.replaceFirst("Hey", "Hi");
        System.out.println(s2);

        // Example 11: Remove a word in String s.
        String s3 = s.replace("how", "");
        System.out.println(s3);

    }
}
