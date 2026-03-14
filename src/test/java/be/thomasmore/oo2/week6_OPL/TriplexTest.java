package be.thomasmore.oo2.week6_OPL;

import be.thomasmore.oo2.week2_OPL.Person;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TriplexTest {
    @Test
    void shelf_canHoldThreeItems() {
        TriplexV1<String> triplexV1 = new TriplexV1<>();
        triplexV1.setItem1("Item 1");
        triplexV1.setItem2("Item 2");
        triplexV1.setItem3("Item 3");

        assertEquals("Item 1", triplexV1.getItem1());
        assertEquals("Item 2", triplexV1.getItem2());
        assertEquals("Item 3", triplexV1.getItem3());
        assertEquals(3, triplexV1.numberOfItems());
    }

    @Test
    void shelf_countsNumberOfNonNullItems() {
        TriplexV1<Integer> triplexV1 = new TriplexV1<>();
        triplexV1.setItem1(111);
        assertEquals(1, triplexV1.numberOfItems());

        triplexV1.setItem3(333);
        assertEquals(2, triplexV1.numberOfItems());
    }

    @Test
    void shelf_canHoldDifferentTypes() {
        TriplexV2<String, Integer, Person> triplexV2 = new TriplexV2<>();
        triplexV2.setItem1("John Travolta");
        triplexV2.setItem2(123);
        triplexV2.setItem3(new Person("Francis Ford Corolla", 75, "New York"));

        assertEquals("John Travolta", triplexV2.getItem1());
        assertEquals(123, triplexV2.getItem2());
        assertEquals("Francis Ford Corolla", triplexV2.getItem3().getName());
    }

    @Test
    void shelf_returnsOptional() {
        TriplexV3<Integer, String, String> triplexV3 = new TriplexV3<>();
        triplexV3.setItem3("Item 3");

        assertTrue(triplexV3.getItem3().isPresent());
        assertTrue(triplexV3.getItem1().isEmpty());
    }
}
