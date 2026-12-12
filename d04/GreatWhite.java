public class GreatWhite extends Shark {
  public GreatWhite(String name) {
    super(name);
  }
  
  @Override
  public boolean canEat(Animal animal) {
    if (animal == this) {
      return false;
    } else if (animal instanceof Canary) {
      return false;
    } else {
      return true;
    }
  }

  @Override
  public void eat(Animal animal) {
    if (canEat(animal) == true) {
      System.out.println(this.name + " ate a " + animal.getType() + " named " + animal.getName() + ".");
      this.smellBlood(false);
    } else {
      if (animal instanceof Canary) {
        System.out.println(name + ": Next time you try to give me that to eat, I'll eat you instead.");
      } else {
        System.out.println(this.name + ": It's not worth my time.");
      }
    }

    if (animal instanceof Shark) {
      System.out.println(name + ": The best meal one could wish for.");
    }
  }
}
