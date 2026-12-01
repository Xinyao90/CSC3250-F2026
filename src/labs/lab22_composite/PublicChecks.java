package lecture22;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** Run this supplied program. You do not need to write JUnit tests. */
public class PublicChecks {
    private static int passed;
    private static int failed;

    public static void main(String[] args) {
        check("a leaf prints its own line", () -> {
            equal("  Apple pie (v), $3.50 -- Apples in a crisp crust\n", capture(applePie(), "  "));
        });
        check("a menu stores an item through MenuComponent", () -> {
            MenuComponent group = new Menu("GROUP", "Sample group");
            MenuComponent leaf = applePie();
            group.add(leaf);
            require(group.getChild(0) == leaf, "expected the same reference");
            expect(NullPointerException.class, () -> group.add(null));
        });
        check("a menu stores another menu", () -> {
            MenuComponent group = new Menu("GROUP", "Sample group");
            MenuComponent subgroup = new Menu("SUBGROUP", "Nested group");
            group.add(subgroup);
            require(group.getChild(0) == subgroup, "expected subgroup reference");
        });
        check("an empty menu prints one header and terminates", () -> {
            equal("EMPTY -- No items yet\n", capture(new Menu("EMPTY", "No items yet"), ""));
        });
        check("getChild preserves insertion order", () -> {
            Menu menu = new Menu("ORDER", "Sample");
            MenuItem first = applePie();
            Menu second = new Menu("SECOND", "Nested");
            menu.add(first);
            menu.add(second);
            require(menu.getChild(0) == first && menu.getChild(1) == second, "wrong child order");
        });
        check("the completed tree prints every node once", () -> {
            equal(List.of(
                "ALL MENUS -- Every meal",
                "  BREAKFAST -- Morning choices",
                "    Pancake breakfast (v), $5.50 -- Pancakes with berries",
                "    Garden omelet (v), $6.25 -- Eggs with garden vegetables",
                "  DINNER -- Evening choices",
                "    Tomato soup (v), $4.75 -- Tomatoes and basil",
                "    Chicken sandwich, $7.25 -- Grilled chicken on bread",
                "    DESSERT -- Something sweet",
                "      Apple pie (v), $3.50 -- Apples in a crisp crust"), capture(MenuDemo.createMenuTree(), "").lines().toList());
        });
        check("MenuDemo attaches dessert below dinner", () -> {
            MenuComponent root = MenuDemo.createMenuTree();
            MenuComponent dinner = root.getChild(1);
            equal("DESSERT", dinner.getChild(2).getName());
            equal("Apple pie", dinner.getChild(2).getChild(0).getName());
        });
        check("Waitress processes a root or a subtree", () -> {
            MenuComponent root = MenuDemo.createMenuTree();
            String output = captureWaitress(new Waitress(root.getChild(1)));
            equal("DINNER -- Evening choices", output.lines().findFirst().orElse(""));
            equal(5L, output.lines().count());
            require(!output.contains("BREAKFAST"), "subtree print should stay within dinner");
        });
        check("repeated print calls start fresh", () -> {
            MenuComponent root = MenuDemo.createMenuTree();
            equal(capture(root, ""), capture(root, ""));
        });
        check("a new nested menu works with the existing Waitress", () -> {
            MenuComponent root = MenuDemo.createMenuTree();
            Waitress waitress = new Waitress(root);
            Menu drinks = new Menu("DRINKS", "Cold choices");
            drinks.add(new MenuItem("Iced tea", "Tea with ice", true, 2.25));
            root.getChild(1).add(drinks);
            String output = captureWaitress(waitress);
            require(output.contains("    DRINKS -- Cold choices\n      Iced tea (v), $2.25 -- Tea with ice\n"), "new submenu was not traversed");
            equal(11L, output.lines().count());
        });
        check("leaf child operations are explicitly unsupported", () -> {
            MenuComponent leaf = applePie();
            expect(UnsupportedOperationException.class, () -> leaf.add(applePie()));
            expect(UnsupportedOperationException.class, () -> leaf.getChild(0));
            expect(UnsupportedOperationException.class, () -> leaf.remove(applePie()));
        });
        check("a menu does not pretend to have a single item price", () -> {
            expect(UnsupportedOperationException.class, () -> new Menu("GROUP", "Sample").getPrice());
        });
        check("removing a child changes later traversal", () -> {
            Menu menu = new Menu("GROUP", "Sample");
            MenuItem pie = applePie();
            menu.add(pie);
            menu.remove(pie);
            equal("GROUP -- Sample\n", capture(menu, ""));
        });
        check("an invalid child index throws IndexOutOfBoundsException", () -> {
            expect(IndexOutOfBoundsException.class, () -> new Menu("EMPTY", "Sample").getChild(0));
        });
        System.out.printf("%n%d passed, %d failed%n", passed, failed);
        if (failed != 0) { System.exit(1); }
    }

    private static MenuItem applePie() {
        return new MenuItem("Apple pie", "Apples in a crisp crust", true, 3.50);
    }

    private static String capture(MenuComponent component, String indent) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            component.print(indent, out);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static String captureWaitress(Waitress waitress) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream out = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            waitress.printMenu(out);
        }
        return bytes.toString(StandardCharsets.UTF_8).replace("\r\n", "\n");
    }

    private static void check(String name, Runnable action) {
        try {
            action.run();
            passed++;
            System.out.println("PASS: " + name);
        } catch (Throwable error) {
            failed++;
            System.out.println("FAIL: " + name + " [" + error.getClass().getSimpleName() + ": " + error.getMessage() + "]");
        }
    }

    private static void require(boolean value, String message) {
        if (!value) { throw new AssertionError(message); }
    }

    private static void equal(Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError("expected " + expected + ", got " + actual);
        }
    }

    private static void expect(Class<? extends Throwable> type, Runnable action) {
        try {
            action.run();
        } catch (Throwable error) {
            if (type.isInstance(error)) { return; }
            throw new AssertionError("expected " + type.getSimpleName() + ", got " + error, error);
        }
        throw new AssertionError("expected " + type.getSimpleName());
    }
}
