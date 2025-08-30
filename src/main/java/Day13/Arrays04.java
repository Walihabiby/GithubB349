package Day13;

import java.util.Arrays;

public class Arrays04 {
    public static void main(String[] args) {

        // binarySearch
        /*

                We use binary search to find a specific element in an array

                - binarySearch is used with .sort() method.
                - You get the index value, if the element exists.
                - You get a negative value, if the element does not exist.

         */

        String[] strArr = {"C", "A", "B", "D", "E", "G", "F", "H"};
        Arrays.sort(strArr);

        int idx = Arrays.binarySearch(strArr, "D");
        System.out.println(idx);

        // Example 1: Write the code that shows you how many words are in a given sentence.
        String sentence = "Hey there, nice to meet you!";
        String[] str = sentence.split(" ");
        System.out.println(Arrays.toString(str));
        System.out.println(str.length);


    }
}