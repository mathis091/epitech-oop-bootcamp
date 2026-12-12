import java.util.*;

public class CustomerOrder {
    private Stock stock;
    private List<Food> items = new ArrayList<>();
    private List<Menu<?, ?>> menus = new ArrayList<>();
    
    public CustomerOrder(Stock stock) {
        this.stock = stock;
    }
    
    public boolean addItem(Food food) throws NoSuchFoodException {
        if (!this.stock.remove(food.getClass())) {
            return false;
        }
        this.items.add(food);
        return true;
    }

    public boolean removeItem(Food food) throws NoSuchFoodException {
        if (!this.items.remove(food)) {
            return false;
        }
        this.stock.add(food.getClass());
        return true;
    }

    public float getPrice() {
        float total = 0;

        for (Menu<?, ?> menu : this.menus) {
            total += menu.getPrice();
        }
        for (Food food : this.items) {
            total += food.getPrice();
        }
        return total;
    }

    public boolean addMenu(Menu<?, ?> menu) throws NoSuchFoodException {
        Class<? extends Food> drink = menu.getDrink().getClass();
        Class<? extends Food> meal = menu.getMeal().getClass();

        if (this.stock.getNumberOf(drink) < 1 || this.stock.getNumberOf(meal) < 1) {
            return false;
        }

        this.stock.remove(drink);
        this.stock.remove(meal);
        this.menus.add(menu);
        return true;
    }

    public boolean removeMenu(Menu<?, ?> menu) throws NoSuchFoodException {
        if (!this.menus.remove(menu)) {
            return false;
        }
        this.stock.add(menu.getDrink().getClass());
        this.stock.add(menu.getMeal().getClass());
        return true;
    }

    public void printOrder() {
        System.out.println("Your order is composed of:");
        for (Menu<?, ?> menu : this.menus) {
            System.out.println("- " + menu.getClass().getSimpleName() + " menu (" + menu.getPrice() + " euros)");
            System.out.println("-> drink: " + menu.getDrink().getClass().getSimpleName());
            System.out.println("-> meal: " + menu.getMeal().getClass().getSimpleName());
        }
        for (Food food : this.items) {
            System.out.println("- " + food.getClass().getSimpleName() + " (" + food.getPrice() + " euros)");
        }
        System.out.println("For a total of " + this.getPrice() + " euros.");
    }
}
