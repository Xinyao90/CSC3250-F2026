package lecture22;

import java.io.PrintStream;
import java.util.Objects;

public class Waitress {
    private final MenuComponent allMenus;

    public Waitress(MenuComponent allMenus) {
        this.allMenus = Objects.requireNonNull(allMenus, "allMenus");
    }

    public void printMenu() {
        allMenus.print();
    }

    public void printMenu(PrintStream out) {
        allMenus.print(out);
    }
}
