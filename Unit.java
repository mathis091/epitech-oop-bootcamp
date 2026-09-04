abstract class Unit implements Fighter {
  protected String name;
  protected int hp;
  protected int ap;
  protected Fighter closeTarget;


  protected Unit(String name, int hp, int ap) {
    this.name = name;
    this.hp = hp;
    this.ap = ap;
  }

  @Override
  public String getName() {
    return this.name;
  }

  @Override
  public int getHp() {
    return this.hp;
  }

  @Override
  public int getAp() {
    return this.ap;
  }

  public Fighter getCloseTarget() {
    return this.closeTarget;
  }
  
  public boolean isAlive() {
    if (this.hp <= 0) {
      return false;
    } else {
      return true;
    }
  }

  public void receiveDamage(int damage) {
    if (this.hp - damage <= 0) {
      this.hp = 0;
    } else {
      this.hp -= damage;
    }
  }

  public boolean moveCloseTo(Fighter fighter) {
    if (isAlive() == false) {
      return false;
    }

    if (this.name == fighter.getName()) {
      return false;
    } else if (fighter == this.closeTarget) {
      return false;
    } else {
      System.out.println(this.name + " is moving closer to " + fighter.getName() + ".");
      this.closeTarget = fighter;
      return true;
    }
  }

  @Override
  public void recoverAP() {
    if (this.ap + 7 > 50) {
      this.ap = 50;
    } else {
      this.ap += 7;
    }
  }
}
