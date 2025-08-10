package scouts;

import attack.MoonTiaraMagic;
import attack.CosmicMoonPower;
import attack.MoonGorgeousMeditation;

public class SailorMoon extends Scout {
    public SailorMoon() {
        super("Sailor Moon", 100, 30,
            new MoonTiaraMagic(),
            new CosmicMoonPower(),
            new MoonGorgeousMeditation()
        );
    }
}
