package be.thomasmore.oo2.week5;

import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StreamTest {
    private static final Logger LOG = LoggerFactory.getLogger(StreamTest.class);


    private String reverse(String source) {
        // reverses the string
        return new StringBuilder(source).reverse().toString();
    }

    private int sortByLength(String s1, String s2) {
        return Integer.compare(s1.length(), s2.length());
    }

    @Test
    public void testListStream() {
        List<String> names = List.of("Alice", "Bob", "Charlie", "David");

        List<String> flatNames = names.stream()
                .filter(name -> name.length() > 3)
                .toList();

        assertEquals(List.of("Alice", "Charlie", "David"), flatNames);
    }

}
