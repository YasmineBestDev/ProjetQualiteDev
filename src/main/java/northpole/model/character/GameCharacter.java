package northpole.model.character;

import northpole.model.food.Food;

import java.util.Random;
import northpole.model.colors.*;


/**
 * A character of the Northpole village.
 *
 * @author Adam Mankai, Yasmine Djebir
 */

/* A character of the Northpole village. */

public abstract sealed class GameCharacter permits Humanoid, Creature {
    /* Maximum value of the hunger, tiredness and Christmas magic indicators. */
    private static final int MAX_INDICATOR_VALUE = 100;
    /* Hunger and tiredness added each time a character moves. */
    private static final int MOVE_COST = 3;

    private static final double HUNGER_CHANCE = 0.5;

    private static final double TIREDNESS_CHANCE = 0.4;

    private static final double NOISE_CHANCE = 0.5;

    private static final int TIME_COST = 5;

    private static final int HUNGRY_LEVEL = 10;

    private static final int HUNGER_MAGIC_LOSS = 10;


    private final String name;
    private final char gender;
    private final int age;

    private int hungerMetric;
    private int tirednessMetric;
    private int christmasMagicMetric;

    private boolean isResting;
    private boolean isNoisy;

    /**
     * Creates a Northpole village character.
     *
     * @param name   the name of the character, letters only
     * @param gender the gender of the character, 'F' or 'M'
     * @param age    the age of the character, zero or more
     * @throws IllegalArgumentException if the name, the gender or the age is invalid
     */

    protected GameCharacter(String name, char gender, int age) {
        this.name = setValidName(name);
        this.gender = setValidGender(gender);
        this.age = setValidAge(age);
        setHungerMetric(0);
        setTirednessMetric(0);
        setIsResting(false);
        setIsNoisy(false);
        setChristmasMagicMetric(50);
    }

    public String getName() {
        return name;
    }

    public char getGender() {
        return gender;
    }

    public int getAge() {
        return age;
    }

    public int getHungerMetric() {
        return hungerMetric;
    }

    public int getTirednessMetric() {
        return tirednessMetric;
    }

    public boolean isResting() {
        return isResting;
    }

    public boolean isNoisy() {
        return isNoisy;
    }

    public int getChristmasMagicMetric() {
        return christmasMagicMetric;
    }

    public final String setValidName(String name) {
        if (name == null || !name.matches("\\p{L}+([ '-]\\p{L}+)*")) {
            throw new IllegalArgumentException("GameCharacter's name must not be empty or contain any special characters.");
        }
        return name;
    }

    public final int setValidAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Indicated age is below 0.");
        }
        return age;
    }

    public final char setValidGender(char gender) {
        if (gender != 'F' && gender != 'M') {
            throw new IllegalArgumentException("Gender must be either male or female.");
        }
        return gender;
    }

    public final void setHungerMetric(int hungerMetric) {
        if (hungerMetric < 0) {
            throw new IllegalArgumentException("Hunger metric is below 0.");
        }
        this.hungerMetric = hungerMetric;
    }

    public final void setTirednessMetric(int tirednessMetric) {
        if (tirednessMetric < 0) {
            throw new IllegalArgumentException("Tiredness metric is below 0.");
        }
        this.tirednessMetric = tirednessMetric;
    }

    public final void setIsResting(boolean isResting) {
        this.isResting = isResting;
    }

    public final void setIsNoisy(boolean isNoisy) {
        this.isNoisy = isNoisy;
    }

    public final void setChristmasMagicMetric(int christmasMagicMetric) {
        if (christmasMagicMetric < 0) {
            throw new IllegalArgumentException("Magic metric is below 0.");
        }
        this.christmasMagicMetric = christmasMagicMetric;
    }

    public void rest() {
        setIsResting(true);
    }

    public void becomeActive() {
        setIsResting(false);
    }

    /**
     * Decreases the hunger of the character after eating.
     *
     * @param food the food eaten
     * @throws IllegalStateException if the character is resting
     */
    public void eat(Food food) {
        if (this.isResting) {
            throw new IllegalStateException("GameCharacter is resting.");
        }
        setHungerMetric(Math.max(0, this.hungerMetric - food.getNutritionalValue()));
    }

    /**
     * Updates hunger and tiredness after moving.
     *
     * @throws IllegalStateException if character is resting
     */

    public void move() {
        if (this.isResting) {
            throw new IllegalStateException("GameCharacter is resting.");
        }
        setHungerMetric(Math.min(MAX_INDICATOR_VALUE, this.hungerMetric + MOVE_COST));
        setTirednessMetric(Math.min(MAX_INDICATOR_VALUE, this.tirednessMetric + MOVE_COST));
    }

    /**
     * Increases the Christmas magic of the character.
     *
     * @param amount: amount of Christmas magic to be added
     */

    public void increaseChristmasMagic(int amount) {
        setChristmasMagicMetric(Math.min(MAX_INDICATOR_VALUE, this.christmasMagicMetric + amount));
    }

    /**
     * Decreases the Christmas magic of the character.
     *
     * @param amount: amount of Christmas magic to be decreased
     */

    public void decreaseChristmasMagic(int amount) {
        setChristmasMagicMetric(Math.max(0, this.christmasMagicMetric - amount));
    }

    public abstract String makeASound();


    public void passTime(Random random) {
        if (random.nextDouble() < HUNGER_CHANCE) {
            setHungerMetric(Math.min(MAX_INDICATOR_VALUE, this.hungerMetric + TIME_COST));
        }
        if (random.nextDouble() < TIREDNESS_CHANCE) {
            setTirednessMetric(Math.min(MAX_INDICATOR_VALUE, this.tirednessMetric + TIME_COST));
        }
        if (random.nextDouble() < NOISE_CHANCE) {
            setIsNoisy(true);
            System.out.println(Colors.CYAN + getName() + Colors.RESET + " : " + makeASound());
        } else {
            setIsNoisy(false);
        }
        if (hungerMetric >= HUNGRY_LEVEL) {
            decreaseChristmasMagic(HUNGER_MAGIC_LOSS);
        }
    }

    
    /**
     * Provides a description of the character.
     *
     * @return class name and character attributes.
     */

    public String getSummary() {
        String summary = getName() + " (" + getClass().getSimpleName() + ")"
                + " | faim " + getHungerMetric()
                + " | fatigue " + getTirednessMetric()
                + " | magie " + getChristmasMagicMetric();
        if (isResting()) {
            summary += " | repos";
        }
        if (isNoisy()) {
            summary += " | bruyant";
        }
        return summary;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "name = '" + getName() + '\'' +
                ", gender = " + getGender() +
                ", age = " + getAge() +
                ", hunger = " + getHungerMetric() +
                ", tiredness = " + getTirednessMetric() +
                ", isResting = " + isResting() +
                ", isNoisy = " + isNoisy() +
                ", magic = " + getChristmasMagicMetric() +
                ')';
    }
}