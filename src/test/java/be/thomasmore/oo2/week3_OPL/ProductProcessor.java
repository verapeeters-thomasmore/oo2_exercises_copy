package be.thomasmore.oo2.week3_OPL;

import org.junit.jupiter.api.Test;

import java.util.*;

public class ProductProcessor {
    @Test
    public void testProductProcessing() {
        Product product1 = new Product("Laptop", 1200.00);
        Product product2 = new Product("Smartphone", 800.00);
        Product product3 = new Product("Tablet", 400.00);
        Product product4 = new Product("Smartwatch", 200.00);
        Product product5 = new Product("Laptop", 1200.00); // Dubbel!! (zelfde naam en prijs)
        Product product6 = new Product("Smart Speaker", 100.00);
        Product product7 = new Product("Camera", 600.00);

        Map<Product, Integer> productMap = new HashMap<>();
        productMap.put(product1, 10);
        productMap.put(product2, 20);

        System.out.println(productMap.get(new Product("Laptop", 1200.00)));
        System.out.println(productMap.get(new Product("Smartphone", 800.00)));

        List<Product> productList = List.of(product1, product2, product3, product4, product5, product6, product7);
        Set<Product> productSet = new HashSet<>(productList);

        System.out.println("Products in the list:");
        productList.forEach(System.out::println);
        System.out.println("\nProducts in the set:");
        productSet.forEach(System.out::println);

        double totalPriceList = productList.stream()
                .mapToDouble(Product::getPrice)
                .sum();
        double totalPriceSet = productSet.stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("\nTotal price of products in the list: " + totalPriceList);
        System.out.println("Total price of products in the set: " + totalPriceSet);
    }
}
