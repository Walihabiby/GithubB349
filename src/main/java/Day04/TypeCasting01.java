package Day04;

public class TypeCasting01 {
    public static void main(String[] args) {

        /*

                Type Casting:
                    - Type casting is the process of converting data types into each other.
                    - byte -> short -> int -> long -> float -> double

                    - If we want to convert a smaller data type, to a bigger one:
                        - Auto Widening

                    - If we want to convert a bigger data type, to a smaller one:
                        - Explicit Narrowing

         */

        // Example 1: Convert byte to int (Auto Widening)
        byte val = 12;
        int valInt = val;

        // Example 2: Convert int to byte (Explicit Narrowing)
        int a = 50;
        byte b = (byte) a;
        System.out.println(b);


        // How do we convert integer to String?
        //int value = 15;
        Integer value = 15;
        String strValue = value.toString();
        System.out.println(strValue); // "15"

        // How do we convert String to integer?
        String x = "500";
        int y =Integer.parseInt(x);
        System.out.println(y);

        // How do we convert String to integer? (A text into integer?)
        String x1 = "HELLO";
        int y1 =Integer.parseInt(x1);
        System.out.println(y1);

    }
}
