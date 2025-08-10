package scouts;

import attack.FireIgnite;
import attack.CelestialFire;

public class SailorMars extends Scout {
    public SailorMars() {
        super("Sailor Mars", 95, 25,
            new FireIgnite(),
            new CelestialFire()
        );
    }
}
