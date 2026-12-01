package lecture22;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/**
 * A group contains components, which may themselves be items or groups.
 * Lab construction rule: build an acyclic tree and give each node one parent.
 * This small example does not implement a parent registry or cycle detector.
 */
public class Menu extends MenuComponent {
    private final List<MenuComponent> children = new ArrayList<>();
    private final String name;
    private final String description;

    public Menu(String name, String description) {
        this.name = Objects.requireNonNull(name, "name");
        this.description = Objects.requireNonNull(description, "description");
    }

    @Override
    public void add(MenuComponent component) {
        // TODO 1: retain the supplied component in children.
        // Reject null with Objects.requireNonNull(component, "component").
        throw new UnsupportedOperationException("TODO 1: add");
    }

    @Override
    public void remove(MenuComponent component) {
        children.remove(component);
    }

    @Override
    public MenuComponent getChild(int index) {
        // TODO 2: return the child at this position.
        throw new UnsupportedOperationException("TODO 2: getChild");
    }

    @Override public String getName() { return name; }
    @Override public String getDescription() { return description; }

    @Override
    public void print(String indent, PrintStream out) {
        // TODO 3: print this menu's header: indent + name + " -- " + description.
        // Traverse children with a fresh iterator, then ask each child to print.
        // Give each child indent + "  ". Do not branch on the child's class.
        throw new UnsupportedOperationException("TODO 3: print");
    }
}
