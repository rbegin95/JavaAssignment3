package attack;

public class MoonGorgeousMeditation extends Attack {
    public MoonGorgeousMeditation() { super("Moon Gorgeous Meditation", 20, 12); }

    @Override
    public boolean isEffectiveAgainst(String enemyName) {
        return enemyName.contains("Eye"); // Fish Eye, Hawk's Eye, Tiger's Eye
    }
}
