public class Snake {
  private String name;
  private int age;
  private int energy = 100;

  public Snake(String name) {
    this.name = name;
    // System.out.println("Hello " + name + "!");
  }

  public Snake(String name, int age) {
    this.name = name;
    this.age = age;
    // System.out.println("Hello " + name + "!");
  }

  public Snake() {
    this.name = "Unknown";
    // System.out.println("Hello!");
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

}
