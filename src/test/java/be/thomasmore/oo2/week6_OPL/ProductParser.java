package be.thomasmore.oo2.week6_OPL;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public class ProductParser {

    public List<Product> parseCsv(List<String> lines) {
        return lines.stream()
                .map(line -> {
                    try {
                        String[] parts = line.split(";");
                        return new Product(parts[0], Double.parseDouble(parts[1]), Integer.parseInt(parts[2]));
                    } catch (Exception e) {
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .toList();
    }

    public double calculateTotalStockValue(List<Product> products) {
        return products.stream()
                .mapToDouble(p -> p.price() * p.stock())
                .sum();
    }

    public Map<String, Long> getProductCountByPriceRange(List<Product> products) {
        return products.stream()
                .collect(java.util.stream.Collectors.groupingBy(p -> {
                    if (p.price() < 10.0) return "BUDGET";
                    if (p.price() < 100.0) return "NORMAL";
                    return "PREMIUM";
                }, java.util.stream.Collectors.counting()));
    }
}