package be.thomasmore.oo2.week1.generics;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TupleTest {

    @Test
    public void testTuple() {
        Tuple<Integer, String> tuple = new TupleImpl<>(1, "Two");
        Integer n1 = tuple.getFirst();
        String n2 = tuple.getSecond();
        assertEquals(1, n1);
        assertEquals("Two", n2);
    }

    @Test
    public void testWildcardTuple() {
        Tuple<? super Integer, String> tuple = new TupleImpl<>(1, "Two");
        Number n1 = (Number) tuple.getFirst();
        String n2 = tuple.getSecond();
        assertEquals(1, n1);
        assertEquals("Two", n2);
    }

}
