package be.thomasmore.oo2.week6_OPL;

public record Product(String name, double price, int stock) {
    public Product {
        if (price < 0 || stock < 0) {
            throw new IllegalArgumentException("Negatieve waarden niet toegestaan");
        }
    }
}