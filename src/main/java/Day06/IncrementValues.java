package Day06;

public class IncrementValues {
    public static void main(String[] args) {

        // Increment Values
        int a = 1;

        a = a + 1; // 2

        a += 1; // 3

        a++; // 4

        System.out.println(a);

        // Decrease Values
        int b = 1;
        b = b - 1; // 0

        b -= 1; // -1

        b--; // -2

        System.out.println(b);


        // Extra
        int c = 10;
        c = c + 2; // 12
        c += 2; // 14

        c = c - 2; // 12
        c -= 2; // 10

        c = c * 2; // 20
        c *= 2; // 40

        c = c / 2; // 20
        c /= 2; // 10

        System.out.println(c);

    }
}
