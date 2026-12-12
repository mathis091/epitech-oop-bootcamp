import java.util.*;

public abstract class Sandwich implements Food {
    protected float price;
    protected int calories;
    protected boolean vegetarian = false;
    protected List<String> ingredients = new ArrayList<>();

    public Sandwich(float price, int calories) {
        this.price = price;
        this.calories = calories;
    }

    @Override 
    public float getPrice() {
        return this.price;
    }

    @Override
    public int getCalories() {
        return this.calories;
    }

    public boolean isVegetarian() {
        return this.vegetarian;
    }

    public List<String> getIngredients() {
        return this.ingredients;
    }
}
