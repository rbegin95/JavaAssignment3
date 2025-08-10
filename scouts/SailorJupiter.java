package scouts;

import attack.SupremeThunder;
import attack.SparklingWidePressure;

public class SailorJupiter extends Scout {
    public SailorJupiter() {
        super("Sailor Jupiter", 110, 20,
            new SupremeThunder(),
            new SparklingWidePressure()
        );
    }
}
