package Day24;

public class Exceptions01 {
    public static void main(String[] args) {

        /*
            Expception Handling:

                        try{
                            ...
                        }catch(error name){
                            ...
                        }

         */

        // .ArithmeticException: / by zero
        division(5,0);

        division2(5,0);

    }


    // Not recommended for handling errors
    public static void division(int a, int b){

        if (b==0)
            System.out.println("Division by zero is not possible.");
        else
            System.out.println(a/b);

    }

    public static void division2(int a, int b){

        try{

            System.out.println(a/b);

        }catch(ArithmeticException e){

            System.out.println("Error! :D");
            System.out.println(e.getMessage());

        }

    }


}
