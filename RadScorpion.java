public class RadScorpion extends Monster {
    private static int counter = 0;
    
    public RadScorpion() {
        super("RadScorpion #" + ++counter, 80, 50);
        System.out.println(this.name + ": Crrr!");

        this.damage = 25;
        this.apcost = 8;
    }

    @Override
    public boolean attack(Fighter fighter) {
        if (fighter instanceof SpaceMarine && !(fighter instanceof AssaultTerminator)) {
            this.damage = 50;
        } else {
            this.damage = 25;
        }
        return super.attack(fighter);
    }
}
