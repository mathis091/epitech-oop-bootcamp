public class SuperMutant extends Monster {
    private static int counter = 0;

    public SuperMutant() {
        super("SuperMutant #" + ++counter, 170, 20);
        System.out.println(this.name + ": Roaarrr!");

        this.damage = 60;
        this.apcost = 20;
    }

    @Override
    public void recoverAP() {
        super.recoverAP();
        if (this.hp + 10 > 170) {
            this.hp = 170;
        } else {
            this.hp += 10;
        }
    }
}
