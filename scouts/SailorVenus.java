package scouts;

import attack.CrescentBeam;
import attack.LoveMeChain;

public class SailorVenus extends Scout {
    public SailorVenus() {
        super("Sailor Venus", 100, 25,
            new CrescentBeam(),
            new LoveMeChain()
        );
    }
}
