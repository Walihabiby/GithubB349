package Day28;

import java.util.ArrayList;
import java.util.List;

public class Lambda04 {
    public static void main(String[] args) {

        // Create a method to find the maximum value in a list
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(10);
        list.add(4);
        list.add(5);
        System.out.println(max(list));

        getMax(list);

    }

    public static int max(List<Integer> list) {
        int max = list.get(0);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) > max) {
                max = list.get(i);
            }
        }
        return max;
    }

    public static void getMax(List<Integer> list) {

        int max =list.stream()
                .distinct()
                .reduce(Integer.MIN_VALUE, (a, b)-> a>b ? a : b);

        System.out.println(max);



    }


}
