public class PlasmaRifle extends Weapon {
  public PlasmaRifle() {
    super("Plasma Rifle", 21, 5, false);
  }

  @Override
  public void attack() {
    System.out.println("PIOU");
  }
}
