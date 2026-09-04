public class PowerFist extends Weapon {
  public PowerFist() {
    super("Power Fist", 21, 5, false);
  }

  @Override
  public void attack() {
    System.out.println("SBAM");
  }
}