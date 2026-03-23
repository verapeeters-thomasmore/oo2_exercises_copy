package be.thomasmore.oo2.week5;

import be.thomasmore.oo2.utilities.Duplex;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReduceTest {
    @Test
    void reduceToMax() {
        List<Integer> list = List.of(1, 20, 33, 14, 5, 2, 19);
        int max = 0; // Gebruik Stream.of(list) en reduce() om het grootste getal te vinden

//        assertEquals(33, max);
    }

    @Test
    void reduceToMin() {
        List<Integer> list = List.of(1, 20, 33, 14, 5, 2, 19);
        int min = 0; // Gebruik Stream.of(list) en reduce() om het kleinste getal te vinden

//        assertEquals(1, min);
    }

    @Test
    void reduceToDecodedString() {
        String words = "Neem van elk woord in deze zin de tweede letter en vorm hiermee een nieuwe String";

        String decoded = ""; // Gebruik Stream.of(words.split(" ")) en reduce() om de tekst te decoderen

//        assertEquals("ealoneiewenoieit", decoded);
    }

    @Test
    void reduceToDuplexSum() {
        List<Duplex<Integer, String>> duplexes = List.of(
                new Duplex<>(2, "De Kat"),
                new Duplex<>(443, "Krabt De Krollen"),
                new Duplex<>(8722, "Van De Trap")
        );

        // Los op met Stream en reduce() door telkens Duplex first en second samen te voegen
        Duplex<Integer, String> totalDuplex = null;

//        assertEquals(new Duplex<>(9167, "De Kat Krabt De Krollen Van De Trap"), totalDuplex);
    }

    @Test
    void reduceToDuration() {
        List<String> minutesLostOnScrolling = List.of(
                "0:23", "1:10", "0:49", "0:09"
        );

        // Stap 1: map elke string naar een formaat dat Duration.parse begrijpt.
        //         Het formaat moet zijn: "PT1H23M" (1 uur en 23 minuten)
        //         Dus: je maakt een nieuwe string die begint met "PT", vervangt de : door H en voegt de M toe.
        //         Zodanig dat bv. 0:23 wordt PT0H23M en 1:10 wordt PT1H10M

        // Stap 2: maak een Duration object van elke string met Duration.parse

        // Stap 3: voeg alle Duration objects samen met reduce() en Duration.plus()

//        Duration duration = minutesLostOnScrolling.stream()

//        assertEquals(Duration.parse("PT2H31M"), duration);
    }
}
