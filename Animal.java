public class Animal {
  protected String name;
  protected int legs;
  protected Type type;
  private static int numberOfAnimals = 0;
  private static int numberOfMammals = 0;
  private static int numberOfFish = 0;
  private static int numberOfBirds = 0;

  protected enum Type {
    MAMMAL, FISH, BIRD
  }

  protected Animal(String name, int legs, Type type) {
    this.name = name;
    this.legs = legs;
    this.type = type;

    this.numberOfAnimals++;
    switch(type) {
      case Type.MAMMAL:
        this.numberOfMammals++;
        break;
      case Type.FISH:
        this.numberOfFish++;
        break;
      case Type.BIRD:
        this.numberOfBirds++;
        break;
    }
    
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

  public int getNumberOfAnimals() {
    if (this.numberOfAnimals > 2) {
      System.out.println("There are currently " + this.numberOfAnimals + " animals in our world." );
    } else if (this.numberOfAnimals == 1) {
      System.out.println("There is currently 1 animal in our world.");
    } else if (this.numberOfAnimals == 0) {
      System.out.println("There are currently 0 animals in our world");
    }

    return(this.numberOfAnimals);
  }

  public int getNumberOfMammals() {
    if (this.numberOfMammals >= 2) {
      System.out.println("There are currently " + this.numberOfMammals + " mammals in our world." );
    } else if (this.numberOfMammals == 1) {
      System.out.println("There is currently 1 mammal in our world.");
    } else if (this.numberOfMammals == 0) {
      System.out.println("There are currently 0 mammals in our world");
    }

    return(this.numberOfMammals);
  }

  public int getNumberOfFish() {
    if (this.numberOfFish >= 2) {
      System.out.println("There are currently " + this.numberOfFish + " fish in our world." );
    } else if (this.numberOfFish == 1) {
      System.out.println("There is currently 1 fish in our world.");
    } else if (this.numberOfFish == 0) {
      System.out.println("There are currently 0 fish in our world");
    }

    return(this.numberOfFish);
  }

  public int getNumberOfBirds() {
    if (this.numberOfBirds >= 2) {
      System.out.println("There are currently " + this.numberOfBirds + " birds in our world." );
    } else if (this.numberOfBirds == 1) {
      System.out.println("There is currently 1 bird in our world.");
    } else if (this.numberOfBirds == 0) {
      System.out.println("There are currently 0 birds in our world");
    }

    return(this.numberOfBirds);
  }

}
