package be.thomasmore.oo2.test1_OPL;

import be.thomasmore.oo2.utilities.FileUtils;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.joining;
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
    void filterOnNumberOfWords() {
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");
        // maak een lijst met daarin alleen de lijnen die meer dan 20 woorden hebben
        // het resultaat is 1 String per lijn, met daarin het aantal woorden gevolgd door de oorspronkelijke lijn
        // Los dit op met 1 aaneengesloten reeks van stream-operaties
        List<String> result = lines.stream()
                .filter(line -> line.split(" ").length  > 20)
                .map(l -> l.split(" ").length +  ": " + l)
                .toList();

        result.forEach(System.out::println);

        assertEquals(14, result.size());
        assertEquals("22: de het een ik je dat van en in niet school huis de boom fiets het werk lopen gaan naar met voor", result.get(0));
        assertEquals("22: werk tijd uur minuut dag week maand jaar morgen gisteren vandaag nu straks altijd nooit soms vaak de het een ik gisteren", result.get(3));
        assertEquals("21: vader moeder broer zus opa oma oom tante neef nicht vriend vijand buurman buurvrouw de het een ik je dat van", result.get(6));
    }

    @Test
    void fiveLargestWordsPerLine() {
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");
        // zoek in elke lijn de 5 grootste woorden
        // het resultaat is 1 String per lijn, met daarin de 5 grootste woorden gescheiden door een streepje
        // Los dit op met 1 aaneengesloten reeks van stream-operaties
        // let op: als een woord meerdere keren voorkomt in een lijn telt dit slechts 1 keer mee

        List<String> result = lines.stream()
                .map(line -> line.split(" "))
                .map(words -> Arrays.asList(words).stream()
                        .distinct()
                        .sorted((w1, w2) -> w2.length() - w1.length())
                        .limit(5)
                        .collect(Collectors.joining(" - ")))
                .toList();

        result.forEach(System.out::println);

        assertEquals(20, result.size());
        assertEquals("school - fiets - lopen - niet - huis", result.get(0));
        assertEquals("kunnen - zeggen - alles - mijn - jaar", result.get(2));
        assertEquals("gisteren - vandaag - minuut - morgen - straks", result.get(5));
    }

    @Test
    void woordScore() {
        List<String> list = List.of("ik", "fiets", "naar", "het", "huis", "langs", "de", "straat");
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");

        int score = lines.stream().flatMap(s -> Arrays.stream(s.split(" ")))
                .filter(list::contains)
                .mapToInt(woord -> list.indexOf(woord) + 1)
                .sum();

        assertEquals(219, score);
    }


}
