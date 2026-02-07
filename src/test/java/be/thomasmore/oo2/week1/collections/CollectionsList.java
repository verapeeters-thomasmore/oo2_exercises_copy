package be.thomasmore.oo2.week1.collections;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class CollectionsList {
    @Test
    void collections() {
        // Basis klasse voor alle verzamelingen: Collection

        Collection c1 = new ArrayList();  // Zonder type, dus kan alles bevatten
        Collection<Object> c2 = new HashSet<>();
        Collection<Integer> c3 = new TreeSet<>();
        Collection<LocalDateTime> c4 = new PriorityQueue<>();
        Collection<CollectionsList> c5 = new Stack<>();

        c1.add("First element in the list");
        c1.add(123.45);
        c1.add(null);

        c2.add(BigDecimal.TEN);
        c2.add(BigDecimal.ONE);
        c2.add(BigDecimal.TWO);

        c3.add(123);
        c4.add(LocalDateTime.now());
        c5.add(new CollectionsList());

        assertEquals(3, c1.size());  // Standaard voor Collection: size() geeft het aantal elementen terug
        assertEquals(BigDecimal.TEN, c2.iterator().next()); // Een iterator stapt over de elementen in de collectie
        assertTrue(c2.contains(BigDecimal.TWO)); // Contains controleert of een element in de collectie zit

        assertTrue(c3.remove(123)); // Remove verwijdert een element uit de collectie
        assertFalse(c3.remove(123)); // Antwoord is false omdat 123 al verwijderd is

        c4.clear();
        assertEquals(0, c4.size()); // Clear verwijdert alle elementen uit de collectie

        assertFalse(c5.isEmpty()); // IsEmpty controleert of de collectie leeg is

        for (Object item : c1) {
            System.out.println(item); // Voor elk item in de collectie, print het item
        }
    }

    @Test
    void list() {
        List<String> l1 = new ArrayList<>();
        l1.add("First");
        l1.add("Second");
        l1.add("Third");

        assertEquals("First", l1.getFirst());
        assertEquals("Second", l1.get(1));
        assertEquals("Third", l1.getLast());

        l1.addFirst("New First");
        //l1.add(10, "New");  // IndexOutOfBoundsException als index groter is dan de grootte van de lijst
        l1.add(1, "New Second");  // IndexOutOfBoundsException als index groter is dan de grootte van de lijst
        assertEquals("New First", l1.get(0));
        assertEquals("New Second", l1.get(1));
    }

    @Test
    void listIterate() {
        List<String> myList = new ArrayList();
        myList.add("Brugge");
        myList.add("Antwerpen");
        myList.add("Mechelen");
        myList.add("Kortrijk");

        List<String> targetList = new ArrayList<>();
        for (String stad : myList) {
            if (stad.contains("en")) {
                targetList.add(stad.toUpperCase());
            }
        }
        targetList.sort(Comparator.naturalOrder());
        System.out.println("Steden met 'en' in de naam (methode 1):");
        targetList.forEach(System.out::println);

        List<String> targetList2 =
                myList.stream().filter(stad -> stad.contains("en"))
                        .map(String::toUpperCase)
                        .sorted()
                        .toList();

        System.out.println("Steden met 'en' in de naam (methode 2):");
        targetList2.forEach(System.out::println);
        assertEquals(targetList, targetList2);
    }
}
