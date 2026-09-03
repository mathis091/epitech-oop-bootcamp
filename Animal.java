public class Animal {
  private String name;
  private int legs;
  private Type type;

  protected enum Type {
    MAMMAL, FISH, BIRD
  }

  protected Animal(String name, int legs, Type type) {
    this.name = name;
    this.legs = legs;
    this.type = type;

    System.out.println("My name is " + this.name + " and I am a " + getType() + "!");
  }

  public String getName() {
    return this.name;
  }

  public int getLegs() {
    return this.legs;
  }

  public String getType() {
    return this.type.toString().toLowerCase();
  }

  public void setName(String name) {
    this.name = name;
  }

}
