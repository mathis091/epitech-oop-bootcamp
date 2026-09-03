public class Cat extends Animal {
  private String color = "grey";

  public Cat(String name) {
    super(name, 4, Animal.Type.MAMMAL);
    System.out.println(this.name + ": MEEEOOWWWW");
  }

  public Cat(String name, String color) {
    super(name, 4, Animal.Type.MAMMAL);
    this.color = color;
    System.out.println(this.name + ": MEEEOOWWWW");
  }

  public String getColor() {
    return this.color;
  }

  public void meow() {
    System.out.println(name + " the " + color + " kitty is meowing.");
  }
}
