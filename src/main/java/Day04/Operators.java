package Day04;

public class Operators {
    public static void main(String[] args) {

        /*

                Arithmetic Operators:
                    +: Addition
                    -: Subtraction
                    /: Division
                    *: Multiplication

         */

        // Multiplication
        int numberOfPeople = 10;
        int money = 200;
        System.out.println(numberOfPeople * money);

        // Division
        /*
                If you used int for both variables, the division would give you 25 as the result.
                That's because it's expecting to give an integer as a result.

                If you use at least one double/float, it will understand that you expect a decimal value,
                so it will give you 25.2
         */
        int numberOfPeople2 = 10;
        double totalMoney = 252;
        System.out.println(totalMoney/numberOfPeople2); // 25.2


        /*

                Logical Operators:
                    &&: AND
                    ||: OR
                    ! : NOT

                    AND:
                        Both sides of the statement should be TRUE, to get a TRUE result.

                    OR:
                        Only one side of the statement should be TRUE, to get a TRUE result.

                    NOT:
                        This operator reverses the result, and makes TRUE-> FALSE, and FALSE-> TRUE

         */

        boolean a = true;
        boolean b = false;

        System.out.println(a); // true
        System.out.println(!a); // false

        System.out.println(a && b); // false
        System.out.println(a || b); // true


        /*

                Comparison Operators
                    <: Less than
                    >: More than
                    <=: Less than or equal to
                    >=: More than or equal to
                    ==: Equal to
                    !=: Not equal to

         */

        boolean c = 3 < 5; // true
        System.out.println(c);

        boolean d = (2+3) == 5; // true
        System.out.println(d);

        boolean e = 2+3 != 5; // false
        System.out.println(e);

    }
}
