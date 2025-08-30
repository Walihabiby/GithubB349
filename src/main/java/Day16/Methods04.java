package Day16;

public class Methods04 {
    public static void main(String[] args) {

        /*

                PassByValue
                    - Whenever you put a variable into a parameter,
                    you are not actually working on THAT parameter,
                    but a clone of it. So, that means you are not
                    modifying the original variable.

         */


        int x = 5;
        int y = 2;

        x = 10;
        System.out.println(add(x, y));

        System.out.println(x);


    }

    public static int add(int a, int b){
        a = 6;
        return a+b;
    }

}
