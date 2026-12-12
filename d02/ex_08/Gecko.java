public class Gecko {
  private String name;
  private int age;
  private int energy = 100;

  public Gecko(String name) {
    this.name = name;
    System.out.println("Hello " + name + "!");
  }

  public Gecko(String name, int age) {
    this.name = name;
    this.age = age;
    System.out.println("Hello " + name + "!");
  }

  public Gecko() {
    this.name = "Unknown";
    System.out.println("Hello!");
  }

  public String getName() {
    return name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public int getEnergy() {
    return energy;
  }

  public void setEnergy(int energy) {
    if (energy < 0) {
      this.energy = 0;
    } else if (energy > 100) {
      this.energy = 100;
    } else {
      this.energy = energy;
    }
  }

  public void status() {
    switch (age) {
      case 0 -> System.out.println("Unborn Gecko");
      case 1, 2 -> System.out.println("Baby Gecko");
      case 3, 4, 5, 6, 7, 8, 9, 10 -> System.out.println("Adult Gecko");
      case 11, 12, 13 -> System.out.println("Old Gecko");
      default -> System.out.println("Impossible Gecko");
    }

  }

  public void hello(String string) {
    System.out.println("Hello " + string + ", I'm " + name + "!");
  }

  public void hello(int nbr) {
    for(int i=0; i<nbr; i++) {
      System.out.println("Hello, I'm " + name + "!");
    }
  }

  public void eat(String food) {
    switch (food.toUpperCase()) {
      case "MEAT":
        System.out.println("Yummy!");
        energy += 10;
        setEnergy(energy);
        break;
      case "VEGETABLE":
        System.out.println("Erk!");
        energy -= 10;
        setEnergy(energy);
        break;
      default:
        System.out.println("I can't eat this!");
    }
   }

  public void work() {
    if (energy >= 25) {
      System.out.println("I'm working T.T");
      setEnergy(energy-9);
    } else {
      System.out.println("Heyyy I'm too sleepy, better take a nap!");
      setEnergy(energy+50);
    }
  }

  public void say(String sentence) {
    System.out.println(sentence);
  }

  public void fraternize(Gecko gecko) {
    if (gecko.getEnergy() < 30 && this.energy < 30) {
      this.say("Not today!");
      gecko.say("Not today!");
    } else if (this.energy < 30) {
      this.say("Sorry " + gecko.getName() + ", I'm too tired to go out tonight.");
      gecko.say("Oh! That's too bad, another time then!");
    } else if (gecko.getEnergy() < 30) {
      gecko.say("Sorry " + this.name + ", I'm too tired to go out tonight.");
      this.say("Oh! That's too bad, another time then!");
    } else {
      this.say("I'm going to drink with " + gecko.getName() + "!");
      gecko.say("I'm going to drink with " + this.name + "!");

      this.setEnergy(this.getEnergy() -30);
      gecko.setEnergy(gecko.getEnergy() -30);
    }
  }

  public void fraternize(Snake snake) {
    if (this.energy >= 10) {
      this.say("LET'S RUN AWAY!!!");
      this.setEnergy(0);
    } else if (this.energy < 10) {
      this.say("...");
    }
  }

}
