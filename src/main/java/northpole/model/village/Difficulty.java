package northpole.model.village;

/**
 * Difficulté de la partie : elle change la magie nécessaire pour gagner.
 *
 * @author Adam Mankai
 */
public enum Difficulty {

    EASY("Facile", 1070),
    MEDIUM("Moyen", 1105),
    HARD("Difficile", 1145);

    private final String label;
    private final int winThreshold;

    Difficulty(String label, int winThreshold) {
        this.label = label;
        this.winThreshold = winThreshold;
    }

    public String getLabel() {
        return label;
    }

    public int getWinThreshold() {
        return winThreshold;
    }

    /** 1 donne facile, 3 donne difficile, tout autre choix donne moyen. */
    public static Difficulty fromChoice(int choice) {
        if (choice == 1) {
            return EASY;
        }
        if (choice == 3) {
            return HARD;
        }
        return MEDIUM;
    }
}