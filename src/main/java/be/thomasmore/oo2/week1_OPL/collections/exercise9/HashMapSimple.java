package be.thomasmore.oo2.week1_OPL.collections.exercise9;

import java.util.HashMap;
import java.util.Map;

public class HashMapSimple {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("Robin", "123456");
        map.put("Azrael", "777777");
        map.put("Dominic", "111111");
        System.out.println(map);

        System.out.println(map.get("Robin"));
        System.out.println(map.containsKey("Azrael"));

        map.put("Robin", "999999");
        System.out.println(map);
    }

}
