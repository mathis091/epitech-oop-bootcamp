public class Shark extends Animal {
  private boolean frenzy = false;

  public Shark(String name) {
    super(name, 0, Animal.Type.FISH);
    System.out.println("A KILLER IS BORN!");
  }

  public void smellBlood(boolean bool) {
    this.frenzy = bool;
  }

  public void status() {
    if (frenzy == true) {
      System.out.println(name + " is smelling blood and wants to kill.");
    } else {
      System.out.println(name + " is swimming peacefully.");
    }
  }

  public boolean canEat(Animal animal) {
    System.out.println("It should not come here");
    return animal != this;
  }

  public void eat(Animal animal) {
    if (canEat(animal) == true) {
      System.out.println(this.name + " ate a " + animal.getType() + " named " + animal.getName() + ".");
      this.frenzy = false;
    } else {
      System.out.println(this.name + ": It's not worth my time.");
    }
  }
}
