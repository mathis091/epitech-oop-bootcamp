import chocolate.*;
import planet.*;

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

  public void sentence() {
    if (this.destination == null) {
      System.out.println(this.name + ": I may have done nothing, but I have " + this.snacks + " Mars to eat at least!");
      }
    }

  public void doActions() {
    System.out.println(this.name + ": Nothing to do.");
    sentence();
  }

  public void doActions(planet.Mars planet) {
    System.out.println(this.name + ": Started a mission!");
    this.destination = planet.getLandingSite();
    sentence();
  }

  public void doActions(chocolate.Mars chocolate) {
    System.out.println(this.name + ": Thanks for this Mars number " + chocolate.getId());
    this.snacks += 1;
    sentence();
  }

  public void doActions(planet.moon.Phobos moon) {
    System.out.println(this.name + ": Started a mission!");
    this.destination = moon.getLandingSite();
    sentence();
  }
}
