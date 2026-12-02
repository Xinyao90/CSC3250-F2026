package labs.bookstore;

import java.util.Objects;

public final class GiftWrap implements Item {
    private final Item inner;

    public GiftWrap(Item inner) {
        this.inner = Objects.requireNonNull(inner);
    }

    @Override
    public String label() {
        return "Gift-wrapped " + inner.label();
    }

    @Override
    public int priceCents() {
        return Math.addExact(inner.priceCents(), 200);
    }
}
