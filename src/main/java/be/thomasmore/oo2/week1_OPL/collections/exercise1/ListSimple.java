package be.thomasmore.oo2.week1_OPL.collections.exercise1;

import java.util.ArrayList;
import java.util.List;

public class ListSimple {
    public static void main(String[] args) {
        List<String> list = new ArrayList<String>();
        list.add("Annie");
        list.add("Mohamed");
        list.add("Edward");
        System.out.println(list);

        list.add(1, "Thomas");
        System.out.println(list);

        list.remove(2);
        System.out.println(list);
        System.out.println(list.size());
    }
}
