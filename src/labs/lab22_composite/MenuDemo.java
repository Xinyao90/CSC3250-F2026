package lecture22;

public class MenuDemo {
    public static void main(String[] args) {
        MenuComponent allMenus = createMenuTree();
        Waitress waitress = new Waitress(allMenus);
        waitress.printMenu();
    }

    public static MenuComponent createMenuTree() {
        Menu allMenus = new Menu("ALL MENUS", "Every meal");
        Menu breakfast = new Menu("BREAKFAST", "Morning choices");
        Menu dinner = new Menu("DINNER", "Evening choices");

        allMenus.add(breakfast);
        allMenus.add(dinner);
        breakfast.add(new MenuItem("Pancake breakfast", "Pancakes with berries", true, 5.50));
        breakfast.add(new MenuItem("Garden omelet", "Eggs with garden vegetables", true, 6.25));
        dinner.add(new MenuItem("Tomato soup", "Tomatoes and basil", true, 4.75));
        dinner.add(new MenuItem("Chicken sandwich", "Grilled chicken on bread", false, 7.25));
        addDessertMenu(dinner);
        return allMenus;
    }

    public static void addDessertMenu(Menu dinner) {
        // TODO 4: create DESSERT (description: Something sweet).
        // Add Apple pie (Apples in a crisp crust, vegetarian, price 3.50).
        // Attach the dessert menu to dinner.
        throw new UnsupportedOperationException("TODO 4: addDessertMenu");
    }
}
