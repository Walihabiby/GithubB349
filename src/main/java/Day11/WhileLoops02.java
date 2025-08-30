package Day11;

public class WhileLoops02 {
    public static void main(String[] args) {

        // Example 1: Write the even numbers from 23 to 12 to the console (including 12)
        // 22, 20, 18, 16, 14, 12

        // from 23 to 12
        int num = 23;

        while (num >= 12) { // continue until 12
            if (num % 2 == 0) { // check if the number is even
                System.out.println(num);
            }
            num--;
        }

        // 12 to 23
        int n = 12;
        while (n < 23){
            if (n%2 == 0){
                System.out.println(n);
            }
            n++;
        }




    }
}
