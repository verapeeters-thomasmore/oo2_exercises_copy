package be.thomasmore.oo2.test1;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StreamsTest {

    @Test
    void countLinesWithHuisOrStraat() {
        // Zoek het aantal lijnen in woorden.txt waarin het woord "huis" of "straat" voorkomt.
        // Los dit op met 1 aaneengesloten reeks van stream-operaties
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
        // Los dit op met 1 aaneengesloten reeks van stream-operaties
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
