package labs.bookstore;

public final class CampusKitStore extends KitStore {
    @Override
    protected Item createKit() {
        return new Bundle("Course kit",
                new Product("Textbook", 4000),
                new Bundle("Supplies",
                        new Product("Notebook", 500),
                        new Product("Pens", 300)));
    }
}
