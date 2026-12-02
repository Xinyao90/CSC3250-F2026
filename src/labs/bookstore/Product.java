package labs.bookstore;

import java.util.Objects;

public record Product(String label, int priceCents) implements Item {
    public Product {
        Objects.requireNonNull(label);
        if (priceCents < 0) {
            throw new IllegalArgumentException("Price must be at least zero.");
        }
    }
}
