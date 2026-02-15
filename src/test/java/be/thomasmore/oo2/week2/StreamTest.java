package be.thomasmore.oo2.week2;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class StreamTest {
    private static final Logger LOG = LoggerFactory.getLogger(StreamTest.class);

    @Test
    public void testListStreamFilter() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> longNames = names.stream()
                .filter(name -> name.length() > 3)
                .toList();

        assertEquals(List.of("Alice", "Charlie", "David"), longNames);
    }

    @Test
    public void testListStreamFilterChain() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> longNames = names.stream()
                .filter(name -> {
                    LOG.info("filtering names containing e: {}", name);
                    return name.contains("e");
                })
                .filter(name -> {
                    LOG.info("filtering names starting with A: {}", name);
                    return name.startsWith("A");
                })
                .toList();

        assertEquals(List.of("Alice"), longNames);
    }

    @Test
    public void testListStreamFilterAndMap() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> mappedAndFilteredNames = names.stream()
                .map(String::toUpperCase)
                .filter(name -> name.contains("A"))
                .toList();

        assertEquals(List.of("ALICE", "CHARLIE", "DAVID"), mappedAndFilteredNames);
    }

    @Test
    public void testListStreamMapToInt() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        IntSummaryStatistics summary = names.stream()
                .mapToInt(String::length)
                .summaryStatistics();

        assertEquals(20, summary.getSum());
        assertEquals(4, summary.getCount());
        assertEquals(3, summary.getMin());
        assertEquals(7, summary.getMax());
        assertEquals(5.0, summary.getAverage());

        assertEquals(List.of("Alice", "Bob", "Charlie", "David"), names);
    }

    @Test
    public void testListStreamMapToIntWithSum() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        int totalLength = names.stream()
                .mapToInt(String::length)
                .sum();

        assertEquals(20, totalLength);
    }

    private String reverse(String source) {
        // reverses the string
        return new StringBuilder(source).reverse().toString();
    }

    @Test
    public void testListStreamSort() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> sortedNames = names.stream()
                .map(this::reverse)
                .sorted()
                .toList();

        assertEquals(List.of("boB", "divaD", "ecilA", "eilrahC"), sortedNames);
    }

    private int sortByLength(String s1, String s2) {
        return Integer.compare(s1.length(), s2.length());
    }

    @Test
    public void testListStreamSortByLength() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> sortedNames = names.stream()
                .sorted(this::sortByLength)
                .toList();

        assertEquals(List.of("Bob", "Alice", "David", "Charlie"), sortedNames);
    }

    @Test
    public void testListStreamForEach() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        names.stream()
                .filter(name -> name.contains("a"))
                .forEach(name -> LOG.info("Name contains 'a': {}", name));
    }

    @Test
    public void testListStreamCollect() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        String nameSummary = names.stream()
                .filter(name -> name.toLowerCase().contains("a"))
                .collect(Collectors.joining(", "));
        assertEquals("Alice, Charlie, David", nameSummary);
    }

    @Test
    public void testListStreamToMap() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        Map<String, String> nameMap = names.stream()
                .filter(name -> name.toLowerCase().contains("a"))
                .collect(Collectors.toMap(String::toUpperCase, name -> name.toLowerCase() + "@example.com"));
        assertEquals("alice@example.com", nameMap.get("ALICE"));
        assertEquals("charlie@example.com", nameMap.get("CHARLIE"));
    }

    @Test
    public void testListStreamAllMatch() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        boolean namesAreValid = names.stream()
                .filter(name -> name.toLowerCase().contains("a"))
                .allMatch(name -> name.length() > 2);
        assertTrue(namesAreValid);
    }

    @Test
    public void testListStreamFlatMap() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> flatNames = names.stream()
                .filter(name -> name.toLowerCase().contains("e"))
                .flatMap(name -> Stream.of(name, reverse(name)))
                .toList();
        assertEquals(List.of("Alice", "ecilA", "Charlie", "eilrahC"), flatNames);
    }

    @Test
    public void testListStreamReduce() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        Optional<String> flatNames = names.stream()
                .reduce((s1, s2) -> "[" + s1 + s2 + "]");
        assertEquals("[[[AliceBob]Charlie]David]", flatNames.get());
    }


}
