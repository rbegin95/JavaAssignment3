package arena;

import scouts.Scout;
import enemies.Enemy;

public class CrystalCastle extends Arena {
    public CrystalCastle() {
        super("Crystal Castle");
    }

    @Override
    public void applyEffect(Scout scout, Enemy enemy) {
        System.out.println("The power of the Crystal Castle heals and strengthens " + scout.getName() + "!");
        scout.heal(10);
        scout.boostPower(5);
    }
}
