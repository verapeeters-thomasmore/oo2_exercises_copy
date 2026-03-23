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

//        assertEquals(5, count);
    }


    @Test
    void filterOnNumberOfWords() {
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");
        // maak een lijst met daarin alleen de lijnen die meer dan 20 woorden bevatten
        // het resultaat is 1 String per lijn, met daarin het aantal woorden gevolgd door de oorspronkelijke lijn
        // Los dit op met 1 aaneengesloten reeks van stream-operaties

//        List<String> result = //TODO
//
//        result.forEach(System.out::println);
//
//        assertEquals(14, result.size());
//        assertEquals("22: de het een ik je dat van en in niet school huis de boom fiets het werk lopen gaan naar met voor", result.get(0));
//        assertEquals("22: werk tijd uur minuut dag week maand jaar morgen gisteren vandaag nu straks altijd nooit soms vaak de het een ik gisteren", result.get(3));
//        assertEquals("21: vader moeder broer zus opa oma oom tante neef nicht vriend vijand buurman buurvrouw de het een ik je dat van", result.get(6));
    }

    @Test
    void fiveLongestWordsPerLine() {
        List<String> lines = FileUtils.readAllLinesFromResource("test1/woorden.txt");
        // zoek in elke lijn de 5 langste woorden
        // het resultaat is 1 String per lijn, met daarin de 5 langste woorden gescheiden door een streepje
        // Los dit op met 1 aaneengesloten reeks van stream-operaties
        // let op: als een woord meerdere keren voorkomt in een lijn telt dit slechts 1 keer mee

//        List<String> result = //TODO
//
//        result.forEach(System.out::println);
//
//        assertEquals(20, result.size());
//        assertEquals("school - fiets - lopen - niet - huis", result.get(0));
//        assertEquals("kunnen - zeggen - alles - mijn - jaar", result.get(2));
//        assertEquals("gisteren - vandaag - minuut - morgen - straks", result.get(5));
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
        assertEquals(219, score);
    }


}
