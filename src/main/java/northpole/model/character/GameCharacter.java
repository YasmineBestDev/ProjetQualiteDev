package northpole.model.character;

import northpole.model.food.Food;

/**
 * @author Adam Mankai
 */
/**
 * A character of the Santa Claus village.
 */

public abstract sealed class GameCharacter permits Humanoid, Creature {

    private final String name;
    private final char gender;
    private final int age;

    private int hungerMetric;
    private int tirednessMetric;
    private int christmasMagicMetric;

    private boolean resting;
    private boolean noisy;


    /**
     * Give the maximum of hunger and fatigue a character can have
     */

    private static final int MAX_INDICATOR_VALUE = 100;

    private static final int MOVE_COST = 5;

    /**
     * Creates a character with a name, a gender, an age and some ability.
     */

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

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    public int getHungerMetric() {
        return hungerMetric;
    }

    public int getAge() {
        return age;
    }

    public int getTirednessMetric() {
        return tirednessMetric;
    }

    public int getChristmasMagicMetric() {
        return christmasMagicMetric;
    }

    public boolean isResting() {
        return resting;
    }

    public boolean isNoisy() {
        return noisy;
    }

    public void rest() {
        this.resting = true;
    }


    public void becomeActive() {
        this.resting = false;
    }

    /**
     * Calculate the new hunger and after eating
     */
    public void eat(Food food) {
        if (this.resting) {
            return;
        }
        int newHunger = this.hungerMetric - food.getNutritionalValue();
        if (newHunger < 0) {
            newHunger = 0;
        }
        this.hungerMetric = newHunger;
    }

    /**
     * Calculate the new hunger after moving
     */
    public void move() {
        if (this.resting) {
            return;
        }
        int newHunger = this.hungerMetric + MOVE_COST;
        if (newHunger > MAX_INDICATOR_VALUE) {
            newHunger = MAX_INDICATOR_VALUE;
        }
        this.hungerMetric = newHunger;


        // Calculate the new tiredness after moving
        int newTiredness = this.tirednessMetric + MOVE_COST;
        if (newTiredness > MAX_INDICATOR_VALUE) {
            newTiredness = MAX_INDICATOR_VALUE;
        }
        this.tirednessMetric = newTiredness;

    }

    /** Increases the Christmas magic of the character, up to the maximum value. */

    public void increaseChristmasMagic(int amount) {
        int newMagic = this.christmasMagicMetric + amount;
        if (newMagic > MAX_INDICATOR_VALUE) {
            newMagic = MAX_INDICATOR_VALUE;
        }
        this.christmasMagicMetric = newMagic;
    }

    /** Decreases the Christmas magic of the character, down to zero. */

    public void decreaseChristmasMagic(int amount) {
        int newMagic = this.christmasMagicMetric - amount;
        if (newMagic < 0) {
            newMagic = 0;
        }
        this.christmasMagicMetric = newMagic;
    }

    public abstract String makeASound();

    /** returns the real type of the character with his hunger, tiredness and magic */
    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "nom='" + name + '\'' +
                ", faim=" + hungerMetric +
                ", fatigue=" + tirednessMetric +
                ", magie=" + christmasMagicMetric +
                ')';
    }
}