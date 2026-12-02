package labs.bookstore;

public abstract class KitStore {
    protected abstract Item createKit();

    public final int orderTotal(PricingPolicy policy, boolean wrapped) {
        Item order = createKit();
        if (wrapped) {
            order = new GiftWrap(order);
        }
        return new Checkout(policy).totalCents(order);
    }
}
