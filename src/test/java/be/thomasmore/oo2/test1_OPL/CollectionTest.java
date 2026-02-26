package be.thomasmore.oo2.test1_OPL;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CollectionTest {

    @Test
    void woordenLijst_zonderStreams() {
        // Oefening op Collections (zonder Stream!)
        // Verzamel de woorden in woorden.txt in een map waarvan de sleutel een letter is
        // en de waarde een lijst van unieke (!) woorden die met die letter beginnen
        // Zoek daarna in een 2e stap de letter (en het aantal) die het vaakst voorkomt als eerste letter
        // bekijk de asserts om beter te snappen wat de bedoeling is!
        // Gebruik de classes uit de Collection-hierarchy die het meest geschikt zijn voor deze oefening

        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        //stap 1:
        Map<String, Set<String>> map = new HashMap<>();
        for (String line : lines) {
            String[] words = line.split(" ");
            for (String word : words) {
                String firstLetter = word.substring(0, 1).toUpperCase();
                map.putIfAbsent(firstLetter, new HashSet<>());
                map.get(firstLetter).add(word);
            }
        }
        map.forEach((k, v) -> System.out.println(k + ": " + v.size()));

        assertEquals(24, map.size());
        assertEquals(10, map.get("A").size());
        assertEquals("[angst, algoritme, appel, altijd, array, alles, als, azijn, avond, automobiel]", map.get("A").toString());
        assertEquals(6, map.get("E").size());
        assertEquals("[ei, eten, en, eieren, einde, een]", map.get("E").toString());
        assertEquals(23, map.get("M").size());
        assertEquals(30, map.get("B").size());
        assertEquals(null, map.get(""));
        assertEquals(null, map.get("Q"));

        //stap 2:
        int maxCount = 0;
        String maxLetter = "";
        for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
            if (entry.getValue().size() > maxCount) {
                maxCount = entry.getValue().size();
                maxLetter = entry.getKey();
            }
        }

        assertEquals(31, maxCount);
        assertEquals("S", maxLetter);
    }

}
