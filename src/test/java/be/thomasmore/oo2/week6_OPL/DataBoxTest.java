package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class DataBoxTest {
    private final DataBox<String> box = new DataBox<>();

    @Test
    void testAddAndSizeStrings() {
        // De box is bij declaratie al aangemaakt: private final DataBox<String> box = new DataBox<>();
        box.add("Item 1");
        box.add("Item 2");

        int size = box.getSize();

        assertEquals(2, size, "Na het toevoegen van twee objecten moet de size 2 zijn.");
    }

    @Test
    void testRemoveDuplicates() {
        box.add("Java");
        box.add("Java");
        box.add("Python");

        box.removeDuplicates();

        assertEquals(2, box.getSize(), "Duplicaten moeten verwijderd zijn.");
    }

    @Test
    void testAsStrings() {
        // We testen hier specifiek met een andere box-type (Integer)
        DataBox<Integer> numberBox = new DataBox<>();
        numberBox.add(10);
        numberBox.add(20);

        List<String> result = numberBox.getItemsAsStrings();

        assertEquals("10", result.get(0));
        assertEquals("20", result.get(1));
        assertTrue(result.get(0) instanceof String);
    }

    @Test
    void testSearchAndSize() {
        box.add("Appel");
        box.add("Peer");
        box.add("Banaan");

        assertEquals(3, box.getSize());
        assertEquals(1, box.getFirstOccurrence("Peer"));
        assertEquals(-1, box.getFirstOccurrence("Kers"));
    }

    @Test
    void testExistsAtIndex() {
        box.add("Eerste");

        Optional<String> valid = box.getItem(0);
        Optional<String> invalid = box.getItem(99);

        assertTrue(valid.isPresent());
        assertEquals("Eerste", valid.get());
        assertTrue(invalid.isEmpty());
    }

    @Test
    void testFlush() {
        box.add("Data");
        List<String> result = box.flush();

        assertEquals(1, result.size());
        assertEquals(0, box.getSize(), "Na een flush moet de box leeg zijn.");
    }
}