package Day11;

import java.util.Arrays;

public class Arrays01 {
    public static void main(String[] args) {

        /*

                Arrays are fixed-size arrays of elements.

                Syntax:
                    datatype[] name = new datatype[size];
                        --> Creates an array with a fixed size, no values assigned.

                    datatype[] name = new datatype[]{element, element, element, ...};
                        --> Creates an array with a fixed size, values assigned.

                System.out.println(Arrays.toString(array)) --> Prints elements of the array

         */

        int a = 10;

        int[] arr = new int[4]; // [0, 0, 0, 0]
        System.out.println(arr);
        System.out.println(Arrays.toString(arr));

        arr[0] = 10;
        System.out.println(arr[0]);

        System.out.println("["+arr[0]+", "+arr[1]+", "+arr[2]+", "+arr[3]+"]");

        // Create a String Array
        String[] names = new String[5];
        System.out.println(Arrays.toString(names)); // [null, null, null , null, null]
        names[0] = "John";
        names[1] = "Jane";
        names[2] = "Jack";
        names[3] = "Bob";
        names[4] = "Mark";
        System.out.println(Arrays.toString(names));

        // Another way to create arrays
        int[] numbers = new int[]{1, 2, 3, 10, 12, 15};

        System.out.println(Arrays.toString(numbers));

    }
}
