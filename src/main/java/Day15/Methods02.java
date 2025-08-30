package Day15;

public class Methods02 {
    public static void main(String[] args) {

        // Method Overloading
        /*

                - We are able to write several methods with the same name

         */
        print();

        print("TEST");

        print(123);

        add(1,2);

        add(1.2, 5.5);

        add(5.5, 2.1, 5);


        welcomeUser("John", 20, 1.80);


        // Write the name of the user, write two numbers, and print:
        /* (... - ...)

                Welcome name!
                The subtraction of the two numbers you have provided is: ...

         */
        welcome2("John", 5, 2);

    }


    public static void print(){
        System.out.println("Hi!");
    }

    public static void print(String s){
        System.out.println("Hello "+s);
    }

    public static void print(int num){
        System.out.println("Hello "+num);
    }

    public static void add(int a, int b){
        System.out.println(a+b);
    }

    public static void add (double a, double b){
        System.out.println(a+b);
    }

    public static void add(double a, double b, int c){
        System.out.println(a+b+c);
    }


    public static void welcomeUser(String name, int age, double height){

        System.out.println("Welcome "+name);
        System.out.println("Your age is: "+age);
        System.out.println("Your height is: "+height);

    }


    public static int sub (int n1, int n2){
        return n1 - n2;
    }

    public static void welcome2(String name, int num1, int num2){

        System.out.println("Welcome "+name);
        System.out.println("The subtraction of the two numbers is: "+ sub(num1, num2));

    }

}

