public class Mage extends Character {
  protected String name;


  public Mage(String name) {
    super(name, "Mage");

    this.life = 100;
    this.strength = 10;
    this.agility = 8;
    this.wit = 3;

    System.out.println(name + ": May the gods be with me.");
  }

  @Override
  public void attack(String weapon) {
    super.attack(weapon);

    if (weapon.equals("magic") || weapon.equals("wand")) {
      System.out.println(this.getName() + ": Feel the power of my " + weapon + "!");
    }
  }
}
