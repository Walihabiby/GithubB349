package Day06;

public class IfStatements03 {
    public static void main(String[] args) {

        /*

                When comparing Non-Primitive values,
                it is always a good practice to compare
                them using .equals() instead of ==

         */

        int a = 1;
        int b = 2;

        if (a == b) {
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }

        String str1 = "Hello";
        String str2 = "Hello";

        // 1st Way (Not the best one!)
        if (str1 == str2) {
            System.out.println("Equal");
        }else{
            System.out.println("Not Equal");
        }

        // 2nd Way (Best Practice)
        if (str1.equals(str2)) {
            System.out.println("Equal");
        }else{
            System.out.println("Not Equal");
        }

        // extra
        if (str1.equals("Hello")) {
            System.out.println("Equal");
        }else{
            System.out.println("Not Equal");
        }


        String name = "JOhN";
        if (name.equalsIgnoreCase("john")) {
            System.out.println("User logged in");
        }else{
            System.out.println("Failed");
        }

    }
}
