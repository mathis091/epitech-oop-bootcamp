import java.util.ArrayList;
import java.util.List;

abstract class SpaceMarine extends Unit {
  protected Weapon weapon;
  private static List<Weapon> equipedWeapons = new ArrayList<>();

  SpaceMarine(String name, int hp, int ap) {
    super(name, hp, ap);
  }

  public Weapon getWeapon() {
    return this.weapon;
  }

  @Override
  public boolean equip(Weapon weapon) {
    if (isAlive() == false) {
      return false;
    }

    if (equipedWeapons.contains(weapon)) {
      return false;
    } else {
      this.weapon = weapon;
      equipedWeapons.add(weapon);
      System.out.println(this.name + " has been equipped with a " + weapon.getName());
      return true;
    }
  }

  @Override
  public boolean attack(Fighter fighter) {
    if (isAlive() == false) {
      return false;
    } else if (this.weapon == null) {
      System.out.println(this.name + ": Hey, this is crazy. I'm not going to fight this empty-handed.");
      return false;
    } else if (weapon.isMelee() == true && this.getCloseTarget() != fighter) {
      System.out.println(this.name + ": I'm too far away from " + fighter.getName() + ".");
      return false;
    } else {
      if (this.weapon.getApcost() <= this.ap) {
        this.ap -= this.weapon.getApcost();
        System.out.println(this.name + " attacks " + fighter.getName() + " with a " + this.weapon.getName() + ".");
        fighter.receiveDamage(this.weapon.getDamage());
        this.weapon.attack();
        return true;
      } else {
        return false;
      }
    }


  }
}
