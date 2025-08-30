package Day09;

public class Loops01 {
    public static void main(String[] args) {

        /*

                1. for-loops
                2. while loops
                3. do-while loops
                4. for-each loops

         */

        /*

                for (declaration; limitation; process){
                    code
                }

         */

        // Example 1: Print "Hello" to the console 5 times
        System.out.println("Hello");
        System.out.println("Hello");
        System.out.println("Hello");
        System.out.println("Hello");
        System.out.println("Hello");

        System.out.println("-------------------------------------------------");

        for (int i = 0; i<5; i++){
            System.out.println("Hello");
        }

        for (int i = 0; i<5; i++){
            System.out.println(i);
        }

        // Example: Write all even numbers from 3 to 20 to the console (including 20)
        // 4, 6, 8, 10, 12, 14, 16, 18
        System.out.println("--------------------------");
        for(int i=3; i<20; i++){
            if (i%2==0){
                System.out.println(i);
            }
        }

        System.out.println("----------------------------------------");

        String str = "Building";
        // Example: Print all characters till we see the value n
        // .charAt(index)
        for (int i=0; i<str.length(); i++){
            if (str.charAt(i) == 'n'){
                break;
            }
            System.out.print(str.charAt(i));
        }



    }
}
