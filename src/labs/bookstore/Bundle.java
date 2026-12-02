package labs.bookstore;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

public final class Bundle implements Item, Iterable<Item> {
    private final String label;
    private final List<Item> children;

    public Bundle(String label, Item... children) {
        this.label = Objects.requireNonNull(label);
        this.children = List.of(children);
    }

    @Override
    public String label() {
        return label;
    }

    @Override
    public int priceCents() {
        int subtotal = 0;
        for (Item child : this) {
            subtotal = Math.addExact(subtotal, child.priceCents());
        }
        return subtotal;
    }

    @Override
    public Iterator<Item> iterator() {
        return children.iterator();
    }
}
