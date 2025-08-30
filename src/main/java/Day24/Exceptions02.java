package Day24;

public class Exceptions02 {
    public static void main(String[] args) {

        // .NumberFormatException: For input string: "1234a"
        numFormatErr("1234a");

        // .StringIndexOutOfBoundsException: Index 20 out of bounds for length 5
        findStrCharacter("hello", 20);

        // .ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 7
        int[] arr = {1,2,3,4,5,6,7};
        arrIdxException(arr, 10);

        System.out.println("------------------------------------------");

        severalCatch("Hello", 5, 0);

        System.out.println("------------------------------------------");

        // .NullPointerException: Cannot invoke "String.length()" because "str" is null
        strLength(null);

        System.out.println("------------------------------------------");

        printAge(-5);

    }

    public static void numFormatErr(String str){

        try{
            int val = Integer.parseInt(str);
            System.out.println(val);
        }catch (NumberFormatException e){
            System.out.println("Conversion Error");
        }

    }

    public static void findStrCharacter(String str, int index){

        try{
            char ch = str.charAt(index);
            System.out.println(ch);
        }catch (StringIndexOutOfBoundsException e){
            System.out.println("Index out of bounds");
        }

    }

    public static void arrIdxException(int[] arr, int index){

        try{
            System.out.println(arr[index]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Index out of bounds");
        }

    }

    public static void severalCatch(String str, int a, int b){

        try{

            int val = a/b;

            char ch = str.charAt(20);

            System.out.println(val);
            System.out.println(ch);

        }catch(ArithmeticException e){
            System.out.println("Arithmetic Error");
        }catch(StringIndexOutOfBoundsException e){
            System.out.println("Index out of bounds");
        }catch(Exception e){
            System.out.println("Something went wrong.");
            System.out.println(e.getMessage());
        }

    }

    public static void strLength(String str){
        try{
            System.out.println(str.length());
        }catch(NullPointerException e){
            System.out.println("String cannot be null");
        }

    }

    public static void printAge(int age){
        if (age<0){
            System.out.println("Age cannot be negative");
            throw new IllegalArgumentException("Age cannot be negative");
        }else{
            System.out.println("Age is: "+age);
        }
    }

}
