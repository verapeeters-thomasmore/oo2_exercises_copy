package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProductParserTest {
    private final ProductParser parser = new ProductParser();

    @Test
    void testNegativePriceInRecord() {
        // Test of de compact constructor van het Record inderdaad een exception gooit
        assertThrows(IllegalArgumentException.class, () -> {
            new Product("Slecht Product", -5.0, 10);
        }, "Een negatieve prijs moet een IllegalArgumentException gooien.");
    }

    @Test
    void testParseValidCsv() {
        List<String> input = List.of("Appel;1.50;10", "Peer;2.00;5");

        List<Product> result = parser.parseCsv(input);

        assertEquals(2, result.size(), "Er moeten 2 producten geparsed worden.");
        assertEquals("Appel", result.get(0).name());
        assertEquals(1.50, result.get(0).price());
        assertEquals(5, result.get(1).stock());
    }

    @Test
    void testParseInvalidCsv() {
        // Een mix van: correct, verkeerd formaat (slechts 2 kolommen), en ongeldige data (tekst ipv prijs)
        List<String> input = List.of(
                "Geldig;10.0;5",
                "Fout_Formaat;5.0",
                "Fout_Data;tekst;10",
                "Geldig2;2.0;1"
        );

        List<Product> result = parser.parseCsv(input);

        assertEquals(2, result.size(), "De foutieve regels moeten genegeerd worden.");
        assertEquals("Geldig", result.get(0).name());
        assertEquals("Geldig2", result.get(1).name());
    }

    @Test
    void testCalculateTotalStockValue() {
        List<Product> products = List.of(
                new Product("Product A", 10.0, 5), // Value: 50.0
                new Product("Product B", 5.0, 10)  // Value: 50.0
        );

        double totalValue = parser.calculateTotalStockValue(products);

        assertEquals(100.0, totalValue, 0.001, "De totale stockwaarde moet 100.0 zijn.");
    }

    @Test
    void testGetProductCountByPriceRange() {
        List<Product> products = List.of(
                new Product("Appel", 1.5, 10),   // BUDGET
                new Product("Peer", 2.5, 10),    // BUDGET
                new Product("Laptop", 999.0, 1), // PREMIUM
                new Product("Muis", 25.0, 2)     // NORMAL
        );

        java.util.Map<String, Long> stats = parser.getProductCountByPriceRange(products);

        assertEquals(2L, stats.get("BUDGET"));
        assertEquals(1L, stats.get("NORMAL"));
        assertEquals(1L, stats.get("PREMIUM"));
    }
}