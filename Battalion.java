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

    public boolean fight() {
        if (characters.size() < 2) {
            return false;
        }

        Character a = characters.get(0);
        Character b = characters.get(1);

        int result = a.compareTo(b);

        if (result > 0) {
            characters.remove(b);
        } else if (result < 0) {
            characters.remove(a);
        } else {
            characters.remove(a);
            characters.remove(b);
        }
        return true;
    }
  }
