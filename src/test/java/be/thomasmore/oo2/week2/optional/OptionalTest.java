package be.thomasmore.oo2.week2.optional;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class OptionalTest {
    @Test
    void checkForContents() {
        Optional<String> opt = Optional.of("Hello");
        assertTrue(opt.isPresent());
        assertFalse(opt.isEmpty());

        opt = Optional.empty();
        assertFalse(opt.isPresent());
        assertTrue(opt.isEmpty());

        opt = Optional.ofNullable(null);
        assertFalse(opt.isPresent());

        opt.ifPresent(
                (contents) -> System.out.println("Value is present: " + contents)
        );
    }

    @Test
    void checkWithDefault() {
        Optional<String> opt = Optional.of("Hello");
        String value = opt.orElse("Default");
        assertTrue(value.equals("Hello"));

        opt = Optional.empty();
        value = opt.orElse("Default");
        assertTrue(value.equals("Default"));

        opt = Optional.ofNullable(null);
        opt.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No value present"));
    }

    @Test
    void checkWithException() {
        Optional<String> opt = Optional.of("Hello");
        String value = opt.orElseThrow(
                () -> new IllegalArgumentException("No value present"));
        assertTrue(value.equals("Hello"));

        final Optional<String> optFinal = Optional.empty();
        assertThrows(IllegalArgumentException.class, () -> {
            optFinal.orElseThrow(
                    () -> new IllegalArgumentException("No value present"));
        });
    }

    @Test
    void filter() {
        Optional<String> opt = Optional.of("Hello");
        Optional<String> filtered = opt.filter((s) -> s.length() == 5);
        assertTrue(filtered.isPresent());
        assertEquals("Hello", filtered.get());

        filtered = opt.filter((s) -> s.isEmpty());
        assertFalse(filtered.isPresent());
    }

    @Test
    void map() {
        Optional<String> opt = Optional.of("Hello");
        Optional<String> mapped = opt.map((s) -> s.toUpperCase());
        assertEquals("HELLO", mapped.get());
    }

    @Test
    void retrievingValues() {
        Optional<String> opt = Optional.of("Hello");
        assertEquals("Hello", opt.get());

        Optional<String> optEmpty = Optional.empty();
        assertEquals("Default", optEmpty.orElse("Default"));
        assertEquals("Default", optEmpty.orElseGet(() -> "Default"));

        Optional<String> optAlternative = optEmpty.or(() -> Optional.of("Bonjour"));
        assertEquals("Bonjour", optAlternative.get());
    }
}
