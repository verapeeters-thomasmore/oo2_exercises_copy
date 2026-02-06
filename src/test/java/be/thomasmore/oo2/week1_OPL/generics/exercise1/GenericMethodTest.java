package be.thomasmore.oo2.week1_OPL.generics.exercise1;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GenericMethodTest {
    // Uitgebreide Generic Method met Bounded Type Parameter
    // <T extends Comparable<T>> zorgt ervoor dat T vergelijkbaar moet zijn (kan gesorteerd worden)
    public static <T extends Comparable<T>> T findMax(List<T> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }

        T max = list.getFirst();
        for (T element : list) {
            // De compareTo-methode is beschikbaar dankzij 'extends Comparable'
            if (element.compareTo(max) > 0) {
                max = element;
            }
        }
        return max;
    }

    @Test
    void findMax_ListOfIntegers() {
        List<Integer> numbers = Arrays.asList(5, 1, 9, 3, 7);
        assertEquals(9, findMax(numbers));
    }

    @Test
    void findMax_ListOfStrings() {
        List<String> words = Arrays.asList("Java", "Collections", "Generics", "API");
        assertEquals("Java", findMax(words));
    }
}
