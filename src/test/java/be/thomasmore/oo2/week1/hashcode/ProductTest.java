package be.thomasmore.oo2.week1.hashcode;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class ProductTest {
    @Test
    void equals_productsAreIdentical_ReturnsTrue() {
        Product product1 = new Product("Laptop", 1200.00);

        assertTrue(product1.equals(new Product("Laptop", 1200.00)));
        assertEquals(product1, new Product("Laptop", 1200.00));
    }

    @Test
    void equals_productNamesAreDifferent_ReturnsFalse() {
        Product product1 = new Product("Laptop", 1200.00);

        assertFalse(product1.equals(new Product("LapTop", 1200.00)));
        assertFalse(product1.equals(new Product("Lappot", 1200.00)));
        assertFalse(product1.equals(new Product("Lap top", 1200.00)));

        assertNotEquals(product1, new Product("LapTop", 1200.00));
        assertNotEquals(product1, new Product("Lappot", 1200.00));
        assertNotEquals(product1, new Product("Lap top", 1200.00));
    }

    @Test
    void equals_productPricesAreDifferent_ReturnsFalse() {
        Product product1 = new Product("Laptop", 1200.00);

        assertFalse(product1.equals(new Product("Laptop", 2100.00)));
        assertFalse(product1.equals(new Product("Laptop", 0)));
        assertFalse(product1.equals(new Product("Laptop", -1200.00)));

        assertNotEquals(product1, new Product("Laptop", 2100.00));
        assertNotEquals(product1, new Product("Laptop", 0));
        assertNotEquals(product1, new Product("Laptop", -1200.00));
    }

    @Test
    void hashCode_UseInSet_ProductsAreNotDuplicated() {
        Set<Product> productSet = new HashSet<>();
        productSet.add(new Product("Laptop", 1200.00));
        productSet.add(new Product("Bike", 850.12));
        assertEquals(2, productSet.size());

        productSet.add(new Product("Laptop", 1200.00));
        assertEquals(2, productSet.size());

        productSet.add(new Product("laptoP", 1200.00));
        assertEquals(3, productSet.size());
    }

    @Test
    void hashCode_UseInMapAsKey_ProductsAreNotDuplicated() {
        Map<Product, Integer> productMap = new HashMap<>();
        productMap.put(new Product("Laptop", 1200.00), 1);
        productMap.put(new Product("Bike", 850.12), 2);
        assertEquals(2, productMap.size());
        productMap.put(new Product("Laptop", 1200.00), 1);
        productMap.put(new Product("Bike", 850.12), 2);
        assertEquals(2, productMap.size());
    }
}
