public class AssaultTerminator extends SpaceMarine {
    public AssaultTerminator(String name) {
        super(name, 150, 30);
        System.out.println(name + " has teleported from space.");
        equip(new PowerFist());
    }

    @Override
    public void receiveDamage(int damage) {
        int reducedDamage;
        if (damage - 3 < 1) {
            reducedDamage = 1;
        } else {
            reducedDamage = damage - 3;
        }

        super.receiveDamage(reducedDamage);
    }
}
