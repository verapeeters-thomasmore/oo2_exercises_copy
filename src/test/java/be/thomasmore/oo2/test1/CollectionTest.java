package be.thomasmore.oo2.test1;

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

        int maxCount = 0;
        String maxLetter = "";

        assertEquals(31, maxCount);
        assertEquals("S", maxLetter);
    }


    @Test
    void lijnenMetHuisOfStraat() {
        // Zoek in hoeveel lijnen in woorden.txt het woord "huis" of "straat" voorkomt.
        // Gebruik hiervoor 1 enkele lijn, gebruik makend van Stream
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        long count = 0;

        assertEquals(5, count);
    }

    @Test
    void woordScore() {
        List<String> list = List.of("ik", "fiets", "naar", "het", "huis", "langs", "de", "straat");
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        // Vervang deze code door 1 enkel Stream statement
        // te beginnen met: int score = lines.stream(). ...
        // Gebruik flatMap, filter en mapToInt
        int score = 0;
        for (String line : lines) {
            String[] words = line.split(" ");
            for (String word : words) {
                if (list.contains(word)) {
                    int woordScore = list.indexOf(word) + 1;
                    score += woordScore;
                }
            }
        }
        // Tot hier vervang je dus alle code.

        // Als je score goed berekend is, kan je deze test probleemloos uitvoeren
        assertEquals(223, score);
    }
}
