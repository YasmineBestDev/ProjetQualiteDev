package northpole.model.character;

/** A character of the Santa Claus village. */

public abstract sealed class GameCharacter permits Humanoid, Creature {

    private final String name;
    private final char gender;
    private final int age;

    private int hungerMetric;
    private int tirednessMetric;
    private int christmasMagicMetric;

    private boolean resting;
    private boolean noisy;

    /** Creates a character with a name, a gender, an age and some ability. */

    protected GameCharacter(String name, char gender, int age) {
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hungerMetric = 0;
        this.tirednessMetric = 0;
        this.resting = false;
        this.noisy = false;
        this.christmasMagicMetric = 50;
    }
}
