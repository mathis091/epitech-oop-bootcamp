public class AfternoonTea<D extends Drink, M extends Dessert> extends Menu<D, M> {
    public AfternoonTea(D drink, M meal) {
        super(drink, meal);
    }
}