import java.util.*;

public class SpaceArena {
    private List<Monster> monsters = new ArrayList<>();
    private List<SpaceMarine> spaceMarines = new ArrayList<>();

    public void enlistMonsters(List<Monster> monsters) {
        for (Monster monster : monsters) {
            if (!this.monsters.contains(monster)) {
                this.monsters.add(monster);
            }
        }
    }

    public void enlistSpaceMarines(List<SpaceMarine> spaceMarines) {
        for (SpaceMarine spaceMarine : spaceMarines) {
            if (!this.spaceMarines.contains(spaceMarine)) {
                this.spaceMarines.add(spaceMarine);
            }
        }
    }

    public boolean fight() {
        boolean missing = false;
        
        if (monsters.isEmpty()) {
            System.out.println("No monsters available to fight.");
            missing = true;
        } 
        
        if (spaceMarines.isEmpty()) {
            System.out.println("Those cowards ran away.");
            missing = true;
        }

        if (missing) {
            return false;
        }

        while (true) {

        }
    }
}
