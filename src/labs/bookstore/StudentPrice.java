package labs.bookstore;

public final class StudentPrice implements PricingPolicy {
    @Override
    public int apply(int subtotalCents) {
        return (int) (subtotalCents * 90L / 100);
    }
}
