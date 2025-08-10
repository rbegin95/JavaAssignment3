package arena;

import scouts.Scout;
import enemies.Enemy;

public abstract class Arena {
    protected String name;

    public Arena(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void applyEffect(Scout scout, Enemy enemy);
}
