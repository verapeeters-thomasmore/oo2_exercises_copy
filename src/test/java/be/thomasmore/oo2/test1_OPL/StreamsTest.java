package be.thomasmore.oo2.test1_OPL;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StreamsTest {

    @Test
    void countLinesWithHuisOrStraat() {
        // Zoek het aantal lijnen in woorden.txt waarin het woord "huis" of "straat" voorkomt.
        // Los dit op met 1 aaneengesloten reeks van stream-operaties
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
