public class PowerFist extends Weapon {
  public PowerFist() {
    super("Power Fist", 8, 50, false);
  }

  @Override
  public void attack() {
    System.out.println("SBAM");
  }
}
