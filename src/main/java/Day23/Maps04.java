package Day23;

import java.util.*;

public class Maps04 {
    public static void main(String[] args) {

        /*

                Normally, you cannot go through the whole map using a for loop.

                BUT, we have a workaround.
                    --> Converting our map into a set.

                When you convert it into a set,
                since you need to store that element as a pair of values,
                    we are using Map.Entry<> data type for that.

         */

        HashMap<String, Integer> userMap = new HashMap<>();
        userMap.put("John", 1234);
        userMap.put("Jane", 4321);
        userMap.put("Jack", 5678);
        userMap.put("Jill", 8765);
        System.out.println(userMap);

        //for (Integer pair : userMap) {}

        Set<Map.Entry<String, Integer>> entrySet = userMap.entrySet();

        for (Map.Entry<String, Integer> entry : entrySet){
            System.out.println(entry);
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        /*
        List<String> list = new ArrayList<>();
        for (String a : list){

        }
         */

    }
}
