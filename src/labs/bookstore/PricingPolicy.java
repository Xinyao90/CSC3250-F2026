package labs.bookstore;

public interface PricingPolicy {
    int apply(int subtotalCents);
}
