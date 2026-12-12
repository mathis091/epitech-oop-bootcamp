public class Gecko {
  private String name;
  private int age;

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
}
