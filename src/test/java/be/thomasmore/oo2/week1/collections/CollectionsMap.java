package be.thomasmore.oo2.week1.collections;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class CollectionsMap {
    @Test
    void collections() {
        // Basis klasse voor alle verzamelingen: Collection

        Collection c1 = new ArrayList();
        Collection c2 = new HashSet();
        Collection c3 = new TreeSet();
        Collection c4 = new PriorityQueue();
        Collection c5 = new Stack();

        assertEquals(0, c1.size());
        assertTrue(c2.isEmpty());
        assertFalse(c3.contains(1));
    }

    @Test
    void listIterate() {
        List<String> l1 = new ArrayList();
        l1.add("Brugge");
        l1.add("Antwerpen");
        l1.add("Mechelen");
        l1.add("Kortrijk");

        String[] cities = {"Brugge", "Antwerpen", "Mechelen", "Kortrijk"};
        List<String> myList = new ArrayList<>();
        myList.addAll(List.of(cities));

        assertThrows(IndexOutOfBoundsException.class, () -> myList.add(10, "Leuven"));
        myList.add(myList.size()-1, "Leuven");

        for (String stad : l1) {
            if (stad.contains("en")) {
                System.out.println(stad.toUpperCase());
            }
        }

// ************ Met streaming API (zie week 5) ************
//        l1.stream().filter(new Predicate<String>() {
//                    @Override
//                    public boolean test(String stad) {
//                        return stad.contains("en");
//                    }
//                })
//                .map(new Function<String, String>() {
//                    @Override
//                    public String apply(String stad) {
//                        return stad.toUpperCase();
//                    }
//                })
//                .forEach(new Consumer<String>() {
//                    @Override
//                    public void accept(String stad) {
//                        System.out.println(stad);
//                    }
//                });
    }

    @Test
    void list() {
        List<String> l1 = new ArrayList();
        l1.add("First element in the list");
        System.out.println(l1.get(0));

        Set<String> l2 = new HashSet();
        l2.add("Value 1");
        l2.add("Value 2");
        l2.add("Value 1");
        System.out.println("The set contains %d unique values".formatted(l2.size()));

        Stack<BigDecimal> l3 = new Stack<>();
        l3.push(BigDecimal.ONE);
        l3.push(BigDecimal.TWO);
        l3.push(BigDecimal.valueOf(12345.6789));
        System.out.print("First element in the stack: ");
        System.out.println(l3.pop());
    }

    @Test
    void map() {
        Map<String, Integer> m1 = new HashMap();
        m1.put("First element in the map", 1);
        m1.put("Second element in the map", 2);
        m1.put("Third element in the map", 3);

        System.out.println(m1.get("First element in the map"));                                 // 1
        System.out.println(m1.getOrDefault("May be not in the list", 100));     // 100

        for (Integer value : m1.values()) System.out.println(value);
        for (String key : m1.keySet()) System.out.println(key);
    }
}
