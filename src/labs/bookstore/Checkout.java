package labs.bookstore;

import java.util.Objects;

public final class Checkout {
    private final PricingPolicy policy;

    public Checkout(PricingPolicy policy) {
        this.policy = Objects.requireNonNull(policy);
    }

    public int totalCents(Item order) {
        int amount = policy.apply(order.priceCents());
        return policy.apply(amount);
    }
}
