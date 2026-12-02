package labs.bookstore;

public final class RegularPrice implements PricingPolicy {
    @Override
    public int apply(int subtotalCents) {
        return subtotalCents;
    }
}
