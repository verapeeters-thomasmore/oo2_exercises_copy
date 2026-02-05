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

    @Test
    void map() {
        Map<String, Integer> m1 = new HashMap();
        m1.put("First", 11);
        m1.put("Second", 22);
        m1.put("Third", 33);

        assertEquals(11, m1.get("First"));
        // Als de sleutel niet bestaat, geeft get() null terug
        assertNull(m1.get("Something else"));
        // GetOrDefault geeft een standaardwaarde terug als de sleutel niet bestaat
        assertEquals(100, m1.getOrDefault("Something else", 100));

        for (Integer value : m1.values()) System.out.println(value);
        for (String key : m1.keySet()) System.out.println(key);
        for (Map.Entry<String, Integer> entry : m1.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

        // Bijwerken van een bestaande sleutel
        m1.replace("First", 50);
        // Vervangt de waarde alleen als de huidige waarde overeenkomt met de opgegeven waarde
        assertFalse(m1.replace("Second", 23, 200));
        m1.put("First", 100);
        assertEquals(100, m1.get("First"));

        // Verwijderen van een sleutel
        m1.remove("Second");
        assertFalse(m1.containsKey("Second"));

        // Probeer een waarde toe te voegen voor een eventueel bestaande sleutel
        assertEquals(33, m1.putIfAbsent("Third", 300));

        // Haal een waarde op voor een bepaalde key,
        // of als die niet gevonden is geef je een defaultWaarde terug
        assertEquals(33, m1.getOrDefault("Third", 99999));
        assertEquals(99999, m1.getOrDefault("UNKNOWN KEY", 99999));
    }
}
