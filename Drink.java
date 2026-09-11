public abstract class Drink implements Food {
    protected boolean aCan = false;
    protected float price;
    protected int calories;

    public Drink(float price, int calories) {
        this.price = price;
        this.calories = calories;
    }

    public boolean isACan() {
        return this.aCan;
    }

    @Override 
    public float getPrice() {
        return this.price;
    }

    @Override
    public int getCalories() {
        return this.calories;
    }
}
