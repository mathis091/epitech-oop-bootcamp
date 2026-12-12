import chocolate.*;
import planet.*;

import java.util.List;
import java.util.ArrayList;

public class Team {
  private String name;
  private List<Astronaut> members = new ArrayList<>();

  public Team(String name) {
    this.name = name;
  }

  public String getName() {
    return this.name;
  }

  public void add(Astronaut astronaut) {
    members.add(astronaut);
  }

  public void remove(Astronaut astronaut) {
    members.remove(astronaut);
  }

  public int countMembers() {
    return members.size();
  }

  public void showMembers() {
    String sentence = this.name + ": ";
    if (members.size() > 0) {
      for (int i = 0; i < members.size(); i++) {
        if (members.get(i).getDestination() != null) {
          sentence += members.get(i).getName() + " on mission";
        } else {
          sentence += members.get(i).getName() + " on standby";
        }

        if (i == members.size() - 1) {
          sentence += ".";
        } else {
          sentence += ", ";
        }
      }
      System.out.println(sentence);
    }
  }

   public void doActions() {
    System.out.println(this.name + ": Nothing to do.");
  }

  public void doActions(planet.Mars planet) {
    for (Astronaut member : members) {
      member.doActions(planet);
    }
  }

  public void doActions(chocolate.Mars chocolate) {
    for (Astronaut member : members) {
      member.doActions(chocolate);
    }
  }

  public void doActions(planet.moon.Phobos moon) {
    for (Astronaut member : members) {
      member.doActions(moon);
    }
  }
}
