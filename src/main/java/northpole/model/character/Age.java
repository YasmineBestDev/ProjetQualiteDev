package northpole.model.character;

/**
 * Age category of a werewolf.
 *
 * @author Adam Mankai
 */
public enum Age {
    YOUNG("jeune", 0),
    ADULT("adulte", 20),
    OLD("vieux", 5);

    private static final int YOUNG_LIMIT = 5;
    private static final int ADULT_LIMIT = 60;

    private final String label;
    private final int levelBonus;

    Age(String label, int levelBonus) {
        this.label = label;
        this.levelBonus = levelBonus;
    }

    public String getLabel() {
        return label;
    }

    public int getLevelBonus() {
        return levelBonus;
    }

    public static Age fromAge(int age) {
        if (age < YOUNG_LIMIT) {
            return YOUNG;
        }
        if (age < ADULT_LIMIT) {
            return ADULT;
        }
        return OLD;
    }

    public Age next() {
        if (this == YOUNG) {
            return ADULT;
        }
        return OLD;
    }
}