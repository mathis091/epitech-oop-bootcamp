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
}
