package be.thomasmore.oo2.week1.collections;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CollectionsMap {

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
