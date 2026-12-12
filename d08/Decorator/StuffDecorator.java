package Decorator;

public class StuffDecorator extends Warrior{
    protected Warrior holder;

    public StuffDecorator(Warrior holder) {
        super(0, 0);
        this.holder = holder;
    }

    @Override
    public int getHp() {
        return this.holder.getHp();
    }

    @Override
    public int getDmg() {
        return this.holder.getDmg();
    }
}
