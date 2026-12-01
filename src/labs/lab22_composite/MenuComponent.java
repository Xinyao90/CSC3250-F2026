package lecture22;

import java.io.PrintStream;

/**
 * Transparent Composite interface: all components expose the same operations.
 * An operation that does not make sense for a component is optional and throws.
 */
public abstract class MenuComponent {
    public void add(MenuComponent component) { throw unsupported("add"); }
    public void remove(MenuComponent component) { throw unsupported("remove"); }
    public MenuComponent getChild(int index) { throw unsupported("getChild"); }
    public String getName() { throw unsupported("getName"); }
    public String getDescription() { throw unsupported("getDescription"); }
    public double getPrice() { throw unsupported("getPrice"); }
    public boolean isVegetarian() { throw unsupported("isVegetarian"); }

    public final void print() {
        print("", System.out);
    }

    public final void print(PrintStream out) {
        print("", out);
    }

    public void print(String indent, PrintStream out) {
        throw unsupported("print");
    }

    protected UnsupportedOperationException unsupported(String operation) {
        return new UnsupportedOperationException(operation + " is unsupported for " + getClass().getSimpleName());
    }
}
