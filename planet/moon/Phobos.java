package planet.moon;
import planet.Mars;

public class Phobos {
  private planet.Mars mars;
  private String landingSite;

  public Phobos(planet.Mars mars, String landingSite) {
    if (mars instanceof planet.Mars) {
      this.mars = mars;
      this.landingSite = landingSite;
      System.out.println("Phobos placed in orbit.");
    } else {
      System.out.println("No planet given.");
    }
  }

  public planet.Mars getMars() {
    return this.mars;
  }

  public String getLandingSite() {
    return this.landingSite;
  } 
}
