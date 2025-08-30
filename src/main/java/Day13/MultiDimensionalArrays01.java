package Day13;

import java.util.Arrays;

public class MultiDimensionalArrays01 {
    public static void main(String[] args) {

        int[] a = new int[5]; // [0, 0, 0, 0, 0]
        a[0] = 5;
        a[1] = 12;
        a[2] = 81;
        a[3] = 45;
        a[4] = 123;
        System.out.println(Arrays.toString(a)); // [5, 12, 81, 45, 123]

        // Task: [ [5, 12], [81,45], [123,0] ]
        int[][] b = new int[3][2];
        // [ [0,0], [0,0], [0,0] ]
        b[0][0] = 5;
        b[0][1] = 12;

        b[1][0] = 81;
        b[1][1] = 45;

        b[2][0] = 123;
        b[2][1] = 0;

        System.out.println(Arrays.toString(b));
        System.out.println(Arrays.deepToString(b));
        System.out.println(b[1][1]);


        String[][] students = {{"John", "Alice"},{"Jane", "Bob"},{"Mark", "Dave"}};
        // [["John","Alice],["Jane","Bob"],["Mark","Dave"]]
        // Example 1: Find the total number of names in the students array above.
        System.out.println(students[0].length); // 2

        int sum = 0;
        for (int i=0; i<students.length; i++){

            sum = sum + students[i].length; // sum += students[i].length;

        }
        System.out.println(sum);

        System.out.println("--------------------------------");
        // Find the students with the name that contains character n, and write their names to the console
        // {{"John", "Alice"},{"Jane", "Bob"},{"Mark", "Dave"}};
        // .contains("n");
        for (int i=0; i<students.length; i++){
            for (int j=0; j<students[i].length; j++){

                String currentStudent = students[i][j];

                if (currentStudent.contains("n")){
                    System.out.println(currentStudent);
                }
            }
        }




    }
}
