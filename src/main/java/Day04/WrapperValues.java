package Day04;

public class WrapperValues {
    public static void main(String[] args) {

        /* WRAPPER CLASSES

                Wrappers, non-primitive versions of primitive data types.

                Primitive:
                    boolean - char - byte - short - int - long - float - double

                Non-Primitive:
                    Boolean, Char, Byte, Short, Integer, Long, Float, Double, String

                - Wrapper classes have methods inside of them.
                - Wrapper values return null by default

         */

        int val = 12;
        Integer val2 = 50;


        int a; // 0
        Integer b; // null

        // Autoboxing --> Primitive -> Non-Primitive
        /*
                num is just a primitive data type, so there are no methods, no extra things.

                num2, is a non-primitive data type, it has methods that we can use in our code now.
         */
        int num = 15;

        Integer num2 = num;


        // Unboxing --> Non-Primitive -> Primitive
        Byte s = 19;
        byte s2 = s;







        // Example
        String str = "15";
        Integer value = 15;

        System.out.println(str.equals(value.toString()));

    }
}
