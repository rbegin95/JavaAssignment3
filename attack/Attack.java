package attack;

import java.util.Random;

public abstract class Attack {
    protected String name;
    protected int minDamage;
    protected int bonusDamage;
    private final Random rand = new Random();

    public Attack(String name, int minDamage, int bonusDamage) {
        this.name = name;
        this.minDamage = minDamage;
        this.bonusDamage = bonusDamage;
    }

    public int calculateDamage() {
        return rand.nextInt(bonusDamage) + minDamage;
    }

    public String getName() { return name; }

    public boolean isEffectiveAgainst(String enemyName) { return false; }
}
