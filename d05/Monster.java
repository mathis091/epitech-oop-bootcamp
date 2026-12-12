abstract class Monster extends Unit {
  protected int damage = 0;
  protected int apcost = 0;

  protected Monster(String name, int hp, int ap) {
    super(name, hp, ap);
  }

  public int getDamage() {
    return this.damage;
  }

  public int getApcost() {
    return this.apcost;
  }

  @Override
  public boolean equip(Weapon weapon) {
    if (isAlive() == true) {
      System.out.println("Monsters are proud and fight with their own bodies.");
      return false;
    } else {
      return false;
    }
  }

  @Override
  public boolean attack(Fighter fighter) {
    if (isAlive() == false) {
      return false;
    }

    if (this.getCloseTarget() != fighter) {
      System.out.println(this.name + ": I'm too far away from " + fighter.getName() + ".");
      return false;
    } else {
      if (this.apcost <= this.ap) {
        this.ap -= this.apcost;
        System.out.println(this.name + " attacks " + fighter.getName() + ".");
        fighter.receiveDamage(this.damage);
        return true;
      } else {
        return false;
      }
    }
  }
}
