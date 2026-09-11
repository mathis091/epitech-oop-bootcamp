import java.util.List;

public class HamSandwich extends Sandwich{
    public HamSandwich() {
        super(4.00f, 230);
        this.ingredients = List.of("tomato", "salad", "chesse", "ham", "butter");
    }
}