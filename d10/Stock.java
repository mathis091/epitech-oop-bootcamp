import java.util.*;

public class Stock {
    private Map<Class<? extends Food>, Integer> stock = new HashMap<>();

    public Stock() {
        stock.put(FrenchBaguette.class, 100);
        stock.put(SoftBread.class, 100);
        stock.put(AppleSmoothie.class, 100);
        stock.put(Coke.class, 100);
        stock.put(HamSandwich.class, 100);
        stock.put(Panini.class, 100);
        stock.put(Cookie.class, 100);
        stock.put(CheeseCake.class, 100);
    }

    public int getNumberOf(Class<? extends Food> foodClass) throws NoSuchFoodException {
        if (!this.stock.containsKey(foodClass)) {
            throw new NoSuchFoodException("No such food type: " + foodClass.getSimpleName() + ".");
        }
        return this.stock.get(foodClass);
    }

    public boolean add(Class<? extends Food> foodClass) throws NoSuchFoodException {
        if (!this.stock.containsKey(foodClass)) {
            throw new NoSuchFoodException("No such food type: " + foodClass.getSimpleName() + ".");
        }
        this.stock.put(foodClass, this.stock.get(foodClass) + 1);
        return true;
    }

    public boolean remove(Class<? extends Food> foodClass) throws NoSuchFoodException {
        if (!this.stock.containsKey(foodClass)) {
            throw new NoSuchFoodException("No such food type: " + foodClass.getSimpleName() + ".");
        }
        if (this.stock.get(foodClass) - 1 < 0) {
            this.stock.put(foodClass, 0);
            return false;
        }
        this.stock.put(foodClass, this.stock.get(foodClass) - 1);
        return true;
    }
}
