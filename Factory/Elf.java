package Factory;

import java.util.*;

public class Elf {
  private Toy toy;
  private List<GiftPaper> papers = new ArrayList<>();
  private Factory factory;

  public Elf(Factory factory) {
    this.factory = factory;
  }

  public boolean pickToy(String toyName) {
    try {
      if (toy == null) {
        Toy toy = this.factory.create(toyName);
        this.toy = toy;
        System.out.println("What a nice one! I would have liked to keep it...");
        return true;
      } else {
        System.out.println("Minute please?! I'm not that fast.");
        return false;
      }
    } catch (NoSuchToyException e) {
      System.out.println("I didn't find any " + toyName + ".");
      return false;
    }
  }

  public boolean pickPapers(int nbr) {
    this.papers = this.factory.getPapers(nbr);
    return true;
  }

  public GiftPaper pack() {
    if (this.toy == null) {
      System.out.println("I don't have any toy, but hey at least it's paper!");
    }

    if (papers.isEmpty()) {
      System.out.println("Wait... I can't pack it with my shirt.");
      return null;
    }
    
    GiftPaper paper = papers.get(0);
    papers.remove(paper);

    if (this.toy != null) {
      paper.wrap(this.toy);
      this.toy = null;
      System.out.println("And another kid will be happy!");
    }
    return paper;
  }
}
