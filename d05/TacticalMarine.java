public class TacticalMarine extends SpaceMarine {
    public TacticalMarine(String name) {
        super(name, 100, 20);
        System.out.println(name + " on duty.");
        equip(new PlasmaRifle());
    }

  @Override
  public void recoverAP() {
    if (this.ap + 12 > 50) {
      this.ap = 50;
    } else {
      this.ap += 12;
    }
  }
}
