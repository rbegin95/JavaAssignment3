package arena;

import scouts.Scout;
import enemies.Enemy;

public class DarkMoonCircus extends Arena {
    public DarkMoonCircus() {
        super("Dark Moon Circus");
    }

    @Override
    public void applyEffect(Scout scout, Enemy enemy) {
        String enemyName = enemy.getName();
        if (enemyName.contains("Eye")) {
            System.out.println("The eerie energy of the Dark Moon Circus empowers " + enemy.getName() + "!");
            enemy.heal(10);
            enemy.boostPower(5);
        } else {
            System.out.println("The circus shifts, but has no major effect.");
        }
    }
}
