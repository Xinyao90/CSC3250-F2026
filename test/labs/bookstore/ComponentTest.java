package labs.bookstore;

import org.junit.jupiter.api.Test;

import java.util.Iterator;

import static org.junit.jupiter.api.Assertions.*;

class ComponentTest {
    @Test
    void studentPriceDiscountsFiveThousandCents() {
        PricingPolicy policy = new StudentPrice();      // Arrange
        int actual = policy.apply(5000);                // Act
        assertEquals(4500, actual);                     // Assert
    }

    @Test
    void studentPriceRoundsDownToWholeCents() {
        assertEquals(89, new StudentPrice().apply(99));
    }

    @Test
    void regularCheckoutChargesTheFullItemPrice() {
        Checkout checkout = new Checkout(new RegularPrice());
        Item book = new Product("Book", 5000);
        assertEquals(5000, checkout.totalCents(book));
    }

    @Test
    void wrapAddsTwoHundredCents() {
        Item wrapped = new GiftWrap(new Product("Notebook", 500));
        assertEquals(700, wrapped.priceCents());
    }

    @Test
    void bundleSumsNestedItems() {
        Bundle supplies = new Bundle("Supplies", new Product("Pens", 300));
        Bundle kit = new Bundle("Kit", new Product("Book", 1200), supplies);
        assertEquals(1500, kit.priceCents());
    }

    @Test
    void bundleIteratorVisitsDirectChildrenInOrder() {
        Item book = new Product("Textbook", 4000);
        Bundle supplies = new Bundle("Supplies", new Product("Pens", 300));
        Bundle kit = new Bundle("Course kit", book, supplies);
        Iterator<Item> cursor = kit.iterator();

        assertSame(book, cursor.next());
        assertSame(supplies, cursor.next());
        assertFalse(cursor.hasNext());
    }
}
