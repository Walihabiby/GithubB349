package Day10;

public class Ternary01 {
    public static void main(String[] args) {

        /*

                        if (condition){
                            ...
                        } else{
                            ...
                        }

         */
        /*

                result = (condition) ? (true) : (false)

                condition: Condition
                true: Statement for true case
                false: Statement for false case
                result: Returned value

         */

        //Example 1: Write the code that calculates the absolute value of a number.
        int a = -5;

        int result = a<0 ? a*-1 : a;

        /*
        int res = 0;
        if (a<0){
            res = a*-1;
        }else{
            res = a;
        }
         */

        /*
        String day = "Monday";
        if (day.equals("Monday")){
            System.out.println(1);
        }else if (day.equals("Tuesday")){
            System.out.println(2);
        }else if (day.equals("Wednesday")){
            System.out.println(3);
        }else{
            System.out.println("...");
        }
         */

        // int dayNumber = day.equals("Monday") ? 1 : (day.equals("Tuesday") ? 2 : );



    }
}
