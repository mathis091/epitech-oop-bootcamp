import java.util.*;

public class Battalion {
    private List<Character> characters = new ArrayList<>();

    public void add(List<? extends Character> characters) {
        this.characters.addAll(characters);
    }

    public void display() {
        for (Character character : characters) {
            System.out.println(character.getName());
        }
    }    
  }
