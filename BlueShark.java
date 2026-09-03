public class BlueShark extends Shark {
  public BlueShark(String name) {
    super(name);
  }

  @Override
  public boolean canEat(Animal animal) {
    if (animal != this && animal.getType().equals("fish")) {
      return true;
    } else {
      System.out.println(animal.getType());
      return false;
    }
  }
}
