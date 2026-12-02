package labs.bookstore;

public final class BudgetKitStore extends KitStore {
    @Override
    protected Item createKit() {
        return new Bundle("Supplies",
                new Product("Notebook", 500),
                new Product("Pens", 300));
    }
}
