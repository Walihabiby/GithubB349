package Day16;

public class Methods03 {
    public static void main(String[] args) {

        System.out.println(add(1, 2));

        System.out.println(add(1, 2, 4));

        System.out.println(add(1, 2, 4, 10));


        System.out.println(add(1, 2, 4, 10, 1, 1, 1));


        System.out.println(isEven(6));

        System.out.println(isAtLeastOneEven(7, 5, 5, 5, 7));

    }


    // Before VarArgs
    public static  int add(int a, int b){
        return a+b;
    }

    public static int add(int a, int b, int c){
        return a+b+c;
    }

    public static int add(int a, int b, int c, int d, int e, int f){
        return a+b+c+d+e+f;
    }

    // After VarArgs
    /*
            ... will make it treated like an array
     */
    public static int add(int... numbers){ // numbers is an integer array now

        // Sum the numbers inside of numbers array.
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }

        return sum;

    }


    // Create a method that checks whether the given value is even or odd.
    // Method will be called isEven.
    // If it is even, you return true. If not, you return false.
    public static boolean isEven(int number){

        boolean isEven = (number % 2 == 0);

        return isEven;

    }

    public static boolean isAtLeastOneEven(int... num){

        boolean isAtLeastOneEven = false;

        for (int x : num) {
            if (x%2==0) {
                System.out.println("Even numbers:"+x);
                isAtLeastOneEven = true;
            }
            else {
                System.out.println("Odd numbers:"+x);}
        }

        return isAtLeastOneEven;
    }


}
