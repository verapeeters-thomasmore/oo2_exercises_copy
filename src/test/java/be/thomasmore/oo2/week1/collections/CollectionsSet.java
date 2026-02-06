package be.thomasmore.oo2.week1.collections;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CollectionsSet {

    @Test
    void set() {
        Set<String> s1 = new HashSet<>();
        s1.add("First");
        s1.add("Second");
        s1.add("Third");
        s1.add("Second");  // dubbel element, wordt genegeerd

        assertEquals(3, s1.size()); // Set bevat geen dubbele waarden, dus size() geeft het aantal unieke elementen terug

        s1.remove("Second");
        assertFalse(s1.contains("Second")); // Contains controleert of een element in de set zit

        String in1lijn = "";
        for (String item : s1) {
            in1lijn += item + " ";
        }

        assertEquals("Third First", in1lijn.trim());  // De volgorde van elementen in een set is niet gegarandeerd
    }

}
