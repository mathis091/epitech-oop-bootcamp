public class Warrior extends Character {
  protected String name;


  public Warrior(String name) {
    super(name, "Warrior");

    this.life = 100;
    this.strength = 10;
    this.agility = 8;
    this.wit = 3;

    System.out.println(name + ": My name will go down in history!");
  }

  @Override
  public void attack(String weapon) {
    super.attack(weapon);

    if (weapon.equals("hammer") || weapon.equals("sword")) {
      System.out.println(this.getName() + ": I'll crush you with my " + weapon + "!");
    }
  }
}
