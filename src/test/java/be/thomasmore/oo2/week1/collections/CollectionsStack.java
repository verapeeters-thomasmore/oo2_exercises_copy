package be.thomasmore.oo2.week1.collections;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.*;

public class CollectionsStack {

    @Test
    void stack() {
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

}
