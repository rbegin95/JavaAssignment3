package scouts;

import attack.BubbleBlast;
import attack.ShineAquaIllusion;

public class SailorMercury extends Scout {
    public SailorMercury() {
        super("Sailor Mercury", 90, 25,
            new BubbleBlast(),
            new ShineAquaIllusion()
        );
    }
}
