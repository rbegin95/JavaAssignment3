package attack;

public class CosmicMoonPower extends Attack {
    public CosmicMoonPower() { super("Cosmic Moon Power", 24, 13); }

    @Override
    public boolean isEffectiveAgainst(String enemyName) {
        return enemyName.equalsIgnoreCase("Queen Beryl");
    }
}
