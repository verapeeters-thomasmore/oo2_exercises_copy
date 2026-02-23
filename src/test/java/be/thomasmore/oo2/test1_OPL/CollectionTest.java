package be.thomasmore.oo2.test1_OPL;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CollectionTest {

    @Test
    void woordenLijst_zonderStreams() {
        // Oefening op Map en Set
        // Verzamel de woorden in woorden.txt in een map waarvan de sleutel een letter is
        // en de waarde een lijst van unieke (!) woorden die met die letter beginnen
        // Zoek daarna de letter (en het aantal) die het vaakst voorkomt als eerste letter

        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");
        Map<String, Set<String>> map = new HashMap<>();
        for (String line : lines) {
            String[] words = line.split(" ");
            for (String word : words) {
                String firstLetter = word.substring(0, 1).toUpperCase();
                map.putIfAbsent(firstLetter, new HashSet<>());
                map.get(firstLetter).add(word);
            }
        }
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

    @Test
    void lijnenMetHuisOfStraat() {
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        long count = lines.stream()
                .filter(l -> l.contains("huis") || l.contains("straat"))
                .count();

        assertEquals(5, count);
    }
    @Test
    void woordScore() {
        List<String> list = List.of("ik", "fiets", "naar", "het", "huis", "langs", "de", "straat");
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        int score = lines.stream().flatMap(s -> Arrays.stream(s.split(" ")))
                .filter(list::contains)
                .mapToInt(woord -> list.indexOf(woord) + 1)
                .sum();

        assertEquals(223, score);
    }


}
