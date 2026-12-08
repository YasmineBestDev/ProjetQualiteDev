package northpole.model.howl;

/**
 * The kinds of howls a lycanthrope can emit.
 *
 * @author Adam Mankai
 */
public enum HowlType {

    PACK("hurlement de meute"),
    DOMINATION("hurlement de domination"),
    SUBMISSION("hurlement de soumission"),
    AGGRESSIVENESS("hurlement d'agressivité");

    private final String label;

    HowlType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}