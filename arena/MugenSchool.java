package arena;

import scouts.Scout;
import enemies.Enemy;

public class MugenSchool extends Arena {
    public MugenSchool() {
        super("Mugen School");
    }

    @Override
    public void applyEffect(Scout scout, Enemy enemy) {
        if (enemy.getName().equals("Pharaoh 90")) {
            System.out.println("Mugen School amplifies Pharaoh 90’s dark energy!");
            enemy.boostPower(8);
            enemy.heal(15);
        } else {
            System.out.println("The school’s dark aura looms, but no one is affected.");
        }
    }
}
