package northpole.model.character;

import northpole.model.food.Food;

import java.util.Random;
import northpole.model.colors.*;


/**
 * A character of the Northpole village.
 *
 * @author Adam Mankai, Yasmine Djebir
 */
public abstract sealed class GameCharacter permits Humanoid, Creature {

    // Valeur maximale de la faim, de la fatigue et de la magie de Noël.
    private static final int MAX_INDICATOR_VALUE = 100;

    // Faim et fatigue ajoutées à chaque déplacement.
    private static final int MOVE_COST = 3;

    // Chance, à chaque tour, d'avoir plus faim.
    private static final double HUNGER_CHANCE = 0.5;

    // Chance, à chaque tour, d'être plus fatigué.
    private static final double TIREDNESS_CHANCE = 0.4;

    // Chance, à chaque tour, de faire du bruit.
    private static final double NOISE_CHANCE = 0.5;

    // Faim et fatigue ajoutées quand le temps passe.
    private static final int TIME_COST = 5;

    // À partir de ce niveau de faim, le personnage perd de la magie.
    private static final int HUNGRY_LEVEL = 10;

    // Magie perdue à chaque tour quand le personnage a faim.
    private static final int HUNGER_MAGIC_LOSS = 5;


    // Le nom, le sexe et l'âge ne changent jamais.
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
        // On vérifie le nom, le sexe et l'âge avant de les garder.
        this.name = setValidName(name);
        this.gender = setValidGender(gender);
        this.age = setValidAge(age);
        setHungerMetric(0);
        setTirednessMetric(0);
        setIsResting(false);
        setIsNoisy(false);
        // Un personnage commence avec 50 de magie de Noël.
        setChristmasMagicMetric(50);
    }

    /** {@return the name of the character} */
    public String getName() {
        return name;
    }

    /** {@return the gender of the character, F or M} */
    public char getGender() {
        return gender;
    }

    /** {@return the age of the character} */
    public int getAge() {
        return age;
    }

    /** {@return the hunger level} */
    public int getHungerMetric() {
        return hungerMetric;
    }

    /** {@return the tiredness level} */
    public int getTirednessMetric() {
        return tirednessMetric;
    }

    /** {@return true if the character is resting} */
    public boolean isResting() {
        return isResting;
    }

    /** {@return true if the character is making noise} */
    public boolean isNoisy() {
        return isNoisy;
    }

    /** {@return the Christmas magic level} */
    public int getChristmasMagicMetric() {
        return christmasMagicMetric;
    }

    /**
     * Checks the name and returns it.
     *
     * @param name the name to check
     * @return the same name, if it is valid
     * @throws IllegalArgumentException if the name is empty or has special characters
     */
    public final String setValidName(String name) {
        if (name == null || !name.matches("\\p{L}+([ '-]\\p{L}+)*")) {
            throw new IllegalArgumentException("GameCharacter's name must not be empty or contain any special characters.");
        }
        return name;
    }

    /**
     * Checks the age and returns it.
     *
     * @param age the age to check
     * @return the same age, if it is valid
     * @throws IllegalArgumentException if the age is below 0
     */
    public final int setValidAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Indicated age is below 0.");
        }
        return age;
    }

    /**
     * Checks the gender and returns it.
     *
     * @param gender the gender to check
     * @return the same gender, if it is valid
     * @throws IllegalArgumentException if the gender is not 'F' or 'M'
     */
    public final char setValidGender(char gender) {
        if (gender != 'F' && gender != 'M') {
            throw new IllegalArgumentException("Gender must be either male or female.");
        }
        return gender;
    }

    /**
     * Sets the hunger level.
     *
     * @param hungerMetric the new hunger level
     * @throws IllegalArgumentException if it is below 0
     */
    public final void setHungerMetric(int hungerMetric) {
        if (hungerMetric < 0) {
            throw new IllegalArgumentException("Hunger metric is below 0.");
        }
        this.hungerMetric = hungerMetric;
    }

    /**
     * Sets the tiredness level.
     *
     * @param tirednessMetric the new tiredness level
     * @throws IllegalArgumentException if it is below 0
     */
    public final void setTirednessMetric(int tirednessMetric) {
        if (tirednessMetric < 0) {
            throw new IllegalArgumentException("Tiredness metric is below 0.");
        }
        this.tirednessMetric = tirednessMetric;
    }

    /**
     * Sets whether the character is resting.
     *
     * @param isResting true if the character rests
     */
    public final void setIsResting(boolean isResting) {
        this.isResting = isResting;
    }

    /**
     * Sets whether the character is making noise.
     *
     * @param isNoisy true if the character is noisy
     */
    public final void setIsNoisy(boolean isNoisy) {
        this.isNoisy = isNoisy;
    }

    /**
     * Sets the Christmas magic level.
     *
     * @param christmasMagicMetric the new magic level
     * @throws IllegalArgumentException if it is below 0
     */
    public final void setChristmasMagicMetric(int christmasMagicMetric) {
        if (christmasMagicMetric < 0) {
            throw new IllegalArgumentException("Magic metric is below 0.");
        }
        this.christmasMagicMetric = christmasMagicMetric;
    }

    /** Makes the character rest. */
    public void rest() {
        setIsResting(true);
    }

    /** Makes the character active again. */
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
     * Increases the Christmas magic of the character, up to 100.
     *
     * @param amount the amount of Christmas magic to add
     */
    public void increaseChristmasMagic(int amount) {
        setChristmasMagicMetric(Math.min(MAX_INDICATOR_VALUE, this.christmasMagicMetric + amount));
    }

    /**
     * Decreases the Christmas magic of the character, down to 0.
     *
     * @param amount the amount of Christmas magic to remove
     */
    public void decreaseChristmasMagic(int amount) {
        setChristmasMagicMetric(Math.max(0, this.christmasMagicMetric - amount));
    }

    /**
     * Returns the sound made by the character.
     *
     * @return the sound
     */
    public abstract String makeASound();

    /**
     * Lets one turn pass. The character may get hungrier, more tired
     * or noisy, and loses Christmas magic if it is hungry.
     *
     * @param random the random generator
     */
    public void passTime(Random random) {
        // La faim peut augmenter.
        if (random.nextDouble() < HUNGER_CHANCE) {
            setHungerMetric(Math.min(MAX_INDICATOR_VALUE, this.hungerMetric + TIME_COST));
        }
        // La fatigue peut augmenter.
        if (random.nextDouble() < TIREDNESS_CHANCE) {
            setTirednessMetric(Math.min(MAX_INDICATOR_VALUE, this.tirednessMetric + TIME_COST));
        }
        // Le personnage peut faire du bruit.
        if (random.nextDouble() < NOISE_CHANCE) {
            setIsNoisy(true);
            System.out.println(Colors.CYAN + getName() + Colors.RESET + " : " + makeASound());
        } else {
            setIsNoisy(false);
        }
        // Un personnage qui a faim perd de la magie.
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