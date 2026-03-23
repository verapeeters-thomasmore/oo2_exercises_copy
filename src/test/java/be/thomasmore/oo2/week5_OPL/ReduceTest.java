package be.thomasmore.oo2.week5_OPL;

import be.thomasmore.oo2.utilities.Duplex;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ReduceTest {
    @Test
    void reduceToMax() {
        List<Integer> list = List.of(1, 20, 33, 14, 5, 2, 19);
        int max = list.stream()
                .reduce((currentMax, nextValue) -> {
                    System.out.println("currentMax=" + currentMax + ", nextValue=" + nextValue);
                    if (nextValue > currentMax) {
                        return nextValue;
                    }
                    else {
                        return currentMax;
                    }
            }).orElse(0); // ==> orElse is de default voor een lege lijst

        assertEquals(33, max);
    }

    @Test
    void reduceToMaxUsingStartValue() {
        List<Integer> list = List.of(1, 20, 33, 14, 5, 2, 19);
        int max = list.stream()
                .reduce(0, (currentMax, nextValue) -> {
                    System.out.println("currentMax=" + currentMax + ", nextValue=" + nextValue);
                    if (nextValue > currentMax) {
                        return nextValue;
                    }
                    else {
                        return currentMax;
                    }
            });

        assertEquals(33, max);
    }

    @Test
    void reduceToMaxUsingLambdaAndMethodReference() {
        List<Integer> list = List.of(1, 20, 33, 14, 5, 2, 19);
        int max = list.stream().reduce((a, b) -> Integer.max(a, b)).orElse(0);

        // Nog kortere schrijfwijze
        max = list.stream().reduce(Integer::max).orElse(0);

        assertEquals(33, max);
    }

    @Test
    void reduceToMin() {
        List<Integer> list = List.of(1, 20, 33, 14, 5, 2, 19);
        int min = 0; // vervang door de juiste code die reduce gebruikt

//        assertEquals(1, min);
    }

    @Test
    void reduceToDecodedString() {
        String words = "Neem van elk woord in deze zin de tweede letter en vorm hiermee een nieuwe String";

        String decoded = Stream.of(words.split(" "))
                .reduce("", (current, next) -> current + next.substring(1, 2));

        assertEquals("ealoneiewenoieit", decoded);
    }

    @Test
    void reduceToDuplexSum() {
        List<Duplex<Integer, String>> duplexes = List.of(
                new Duplex<>(2, "De Kat"),
                new Duplex<>(443, "Krabt De Krollen"),
                new Duplex<>(8722, "Van De Trap")
        );

        Duplex<Integer, String> totalDuplex = duplexes.stream()
                .reduce(new Duplex<>(0, ""), (current, next) ->
                        new Duplex<>(current.first() + next.first(), current.second().trim() + " " + next.second()));

        assertEquals(new Duplex<>(9167, "De Kat Krabt De Krollen Van De Trap"), totalDuplex);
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

        // Stap 3: voeg alle Duration objects samen met reduce()

        Duration duration = minutesLostOnScrolling.stream()
                .map(text -> "PT" + text.replace(":", "H") + "M")
                .map(text -> Duration.parse(text))
                .reduce(Duration.ZERO, (current, next) -> current.plus(next));

        assertEquals(Duration.parse("PT2H31M"), duration);
    }
}
