package Day18;

public class StringBuilder02 {
    public static void main(String[] args) {

        /*

                1 char = 2 bytes


         */

        StringBuilder sb = new StringBuilder();
        System.out.println(sb.length()); // 0
        System.out.println(sb.capacity()); // 16

        sb.append("Hiaaaaaaaaaaaaaaaa"); // 18
        System.out.println(sb.capacity()); // 34 // double the amount + 2


        // Can I change the default capacity?
        StringBuilder sb1 = new StringBuilder(5);
        System.out.println(sb1.capacity());
        sb1.append("Testtt");
        System.out.println(sb1.capacity());

        // Reverse the characters of a text
        sb1.reverse();
        System.out.println(sb1);

        // Delete a character at a specific index
        sb1.deleteCharAt(3);
        System.out.println(sb1);

        // Delete a sequence of characters
        sb1.delete(0, 3); // 3rd index is excluded
        System.out.println(sb1);


        sb1.append("Heytest123hello");
        System.out.println(sb1);


        // Replace a place in a text
        sb1.replace(9, 12, "------");
        System.out.println(sb1);

        // Insert a value into a specific index
        sb1.insert(2, "New");
        System.out.println(sb1);

        // String to StringBuilder
        String str = "Test";
        StringBuilder sb2 = new StringBuilder(str);

        // StringBuilder to String
        String converted = sb1.toString();
        System.out.println(converted);

        System.out.println("---------------------------------");

        // Character Order Comparison
        StringBuilder sb3 = new StringBuilder("John");
        StringBuilder sb4 = new StringBuilder("Jane");
        int result = sb4.compareTo(sb3);
        System.out.println(result);

        /*
                a
                b
                c
                d
                e
                f
                ...
         */

        // HW: Create several StringBuilder texts, and print them in the right order


    }
}
