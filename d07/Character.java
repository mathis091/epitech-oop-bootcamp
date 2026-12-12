public abstract class Character implements Movable, Comparable<Character> {
  protected String name;
  protected int life = 50;
  protected int agility = 2;
  protected int strength = 2;
  protected int wit = 2;
  protected int capacity = 0;

  protected final String RPGClass;

  public Character(String name, String RPGClass) {
    this.name = name;
    this.RPGClass = RPGClass;
  }

  public Character(String name, String RPGClass, int capacity) {
    this.name = name;
    this.RPGClass = RPGClass;
    this.capacity = capacity;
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

  public String getRPGClass() {
    return this.RPGClass;
  }

  public int getCapacity() {
    return this.capacity;
  }

  public void attack(String weapon) {
    System.out.println(this.name + ": Rrrrrrrrr....");
  }

  @Override
  public void moveRight() {
    System.out.println(this.name + ": moves right");
  }

  @Override
  public void moveLeft() {
    System.out.println(this.name + ": moves left");
  }

  @Override 
  public void moveForward() {
    System.out.println(this.name + ": moves forward");
  }

  @Override
  public void moveBack() {
    System.out.println(this.name + ": moves back");
  }

  public final void unsheathe() {
    System.out.println(this.name + ": unsheathes his weapon.");
  }

  @Override
  public int compareTo(Character other) {
    if (other != this) {
      if (other.getRPGClass() == this.getRPGClass()) {
        return Integer.compare(this.getCapacity(), other.getCapacity());
      } else if (this.getRPGClass() == "Mage" && other.getRPGClass() == "Warrior") {
        if (other.getCapacity() % this.getCapacity() == 0) {
          return -1;
        } else {
          return 1;
        }
      } else if (this.getRPGClass() == "Warrior" && other.getRPGClass() == "Mage") {
        if (this.getCapacity() % other.getCapacity() == 0) {
          return 1;
        } else {
          return -1;
        }
      }
    }
    return 0;
  }
}
