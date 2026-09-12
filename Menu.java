public abstract class Menu <D extends Food, M extends Food> {
    protected D drink;
    protected M meal;

    public Menu(D drink, M meal) {
        this.drink = drink;
        this.meal = meal;
    }

    public D getDrink() {
        return this.drink;
    }

    public M getMeal() {
        return this.meal;
    }

    public float getPrice() {
        return (this.drink.getPrice() + this.meal.getPrice()) * 0.90f;
    }
}
