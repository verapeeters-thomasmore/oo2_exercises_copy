package be.thomasmore.oo2.week1_OPL.collections.exercise3;

import java.util.HashSet;
import java.util.Set;

public class SetSimple {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<Integer>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(20);
        set.add(40);
        System.out.println(set);

        System.out.println(set.contains(30));
        System.out.println(set.contains(100));
    }
}
