package lecture22;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Objects;

public class MenuItem extends MenuComponent {
    private final String name;
    private final String description;
    private final boolean vegetarian;
    private final double price;

    public MenuItem(String name, String description, boolean vegetarian, double price) {
        this.name = Objects.requireNonNull(name, "name");
        this.description = Objects.requireNonNull(description, "description");
        this.vegetarian = vegetarian;
        this.price = price;
    }

    @Override public String getName() { return name; }
    @Override public String getDescription() { return description; }
    @Override public boolean isVegetarian() { return vegetarian; }
    @Override public double getPrice() { return price; }

    @Override
    public void print(String indent, PrintStream out) {
        out.printf(Locale.ROOT, "%s%s%s, $%.2f -- %s%n",
                indent, name, vegetarian ? " (v)" : "", price, description);
    }
}
