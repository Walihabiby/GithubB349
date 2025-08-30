package Day18;

public class StringBuilder01 {
    public static void main(String[] args) {

        String str = "Hello";

        String str2 = str;

        if (str == str2) {
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }

        str += "!"; // Hello!
        if (str == str2) {
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }


        // StringBuilder
        StringBuilder sb = new StringBuilder("Hi");

        StringBuilder sb2 = sb;

        if (sb == sb2){
            System.out.println("EQUAL");
        }else{
            System.out.println("NOT EQUAL");
        }

        sb2.append("TEST");
        if (sb == sb2){
            System.out.println("EQUAL");
        }else{
            System.out.println("NOT EQUAL");
        }

        System.out.println(sb);
        System.out.println(sb2);


    }
}
