public class Astronaut {
  private String name;
  private int snacks = 0;
  private String destination = null;

  private static int nextId = 0;
  private int id;
  
  public Astronaut(String name) {
    this.id = nextId++;
    this.name = name;

    System.out.println(this.name + " ready for launch!");
  }

  public int getId() {
    return this.id;
  }

  public String getName() {
    return this.name;
  }

  public int getSnacks() {
    return this.snacks;
  }

  public String getDestination() {
    return this.destination;
  }
}
