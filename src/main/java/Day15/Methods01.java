package Day15;

public class Methods01 {
    public static void main(String[] args) {

        /*

                public static returnType name(parameters){

                }

                returnType: What do you want to return in result of this method?
                name: Just a method name
                parameters: If you want, get parameters from the user

                Return Types:
                    - int, String, etc.: To return these types of data
                    - void: To NOT return anything.


                You DON'T have to get parameters from the user (see announce method),
                but if you do, you can always declare it that way.

         */

        System.out.println(1*2);

        announce();

        int result = add(5, 2);
        System.out.println(result);


        System.out.println(mul(3, 5));


        print("asd");



    }

    // void: Not returning anything
    public static void announce(){
        System.out.println("Hi! I'm announced!");
    }

    public static int add(int num1, int num2){
        return num1 + num2;
    }

    // Example 1: Create a method that multiplies two numbers
    public static int mul(int num1, int num2){
        return num1 * num2;
    }

    // Example 2: Create a method that prints back the entered parameter (word) to the console
    public static void print(String word){
        System.out.println(word);
    }

}
