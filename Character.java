public abstract class Character {
  protected String name;
  protected int life = 50;
  protected int agility = 2;
  protected int strength = 2;
  protected int wit = 2;

  private final String RPGClass;

  public Character(String name, String RPGClass) {
    this.name = name;
    this.RPGClass = RPGClass;
  }

  public String getName() {
    return this.name;
  }

  public int getLife() {
    return this.life;
  }

  public int getAgility() {
    return this.agility;
  }

  public int getStrength() {
    return this.strength;
  }

  public int getWit() {
    return this.wit;
  }

  public String GetRPGClass() {
    return this.RPGClass;
  }

  public void attack(String weapon) {
    System.out.println(this.name + ": Rrrrrrrrr....");
  }
}
