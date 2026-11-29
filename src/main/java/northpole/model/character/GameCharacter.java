package northpole.model.character;

import northpole.model.food.Food;

/**
 * @author Adam Mankai, Yasmine Djebir
 */

/**
 * A character of the Northpole village.
 */

public abstract sealed class GameCharacter permits Humanoid, Creature {

    private final String name;
    private final char gender;
    private final int age;

    private int hungerMetric;
    private int tirednessMetric;
    private int christmasMagicMetric;

    private boolean isResting;
    private boolean isNoisy;


    /**
     * Give the maximum of hunger and fatigue a character can have
     */

    private static final int MOVE_COST = 3;

    /**
     * Creates a Northpole village character, with the following attributes :
     * 
     * @param name
     * @param gender
     * @param age
     * @param hungerMetric: level of hunger, ranging from 0 to 100
     * @param tirednessMetric: level of tiredness, ranging from 0 to 100
     * @param isResting: indicates whether the character is resting or not
     * @param isNoisy: indicates whether the character is noisy or not
     * @param christmasMagicMetric : level of Christmas magic
     * 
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
        throw new IllegalArgumentException("Character's name must not be empty or contain any special characters.");
    }
        return name;
    }

    public final int setValidAge(int age){
        if (age<0){
            throw new IllegalArgumentException("Indicated age is below 0.");
        }
        return age;
    }

    public final char setValidGender(char gender){
        if (gender != 'F' && gender != 'M'){
            throw new IllegalArgumentException("Gender must be either male or female.");
        }
        return gender;
    }

    public final void setHungerMetric(int hungerMetric){
        if (hungerMetric<0){
            throw new IllegalArgumentException("Hunger metric is below 0.");
        }
        this.hungerMetric = hungerMetric;
    }

    public final void setTirednessMetric(int tirednessMetric){
        if (tirednessMetric<0){
            throw new IllegalArgumentException("Tiredness metric is below 0.");
        }
        this.tirednessMetric = tirednessMetric;
    }

    public final void setIsResting(boolean isResting){
        this.isResting = isResting;
    }

    public final void setIsNoisy(boolean isNoisy){
        this.isNoisy = isNoisy;
    }

    public final void setChristmasMagicMetric(int christmasMagicMetric){
        if (christmasMagicMetric<0){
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
     * Updates hunger and after eating.
     *
     * @param food: amount of food to be consummed, strictly positive
     * @throws IllegalStateException if character is resting
     * @throws IllegalArgumentException if food nutritional value is negative
     **/

    public void eat(Food food) {
        if (this.isResting) {
            throw new IllegalStateException("Character is resting.");
        }
        setHungerMetric(Math.max(0, this.hungerMetric - food.getNutritionalValue()));
    }

    /**
     * Updates hunger and tiredness after moving.
     * 
     * @throws IllegalStateException if character is resting
     **/

    public void move() {
        if (this.isResting) {
            throw new IllegalStateException("Character is resting.");
        }
        setHungerMetric(Math.min(100, this.hungerMetric + MOVE_COST));
        setTirednessMetric(Math.min(100, this.tirednessMetric + MOVE_COST));
    }

    /** Increases the Christmas magic of the character. 
     * 
     * @param amount: amount of Christmas magic to be added
    **/

    public void increaseChristmasMagic(int amount) {
        setChristmasMagicMetric(Math.min(100, this.christmasMagicMetric+amount));
    }

    /** Decreases the Christmas magic of the character.
     * 
     * @param amount: amount of Christmas magic to be decreased
    **/

    public void decreaseChristmasMagic(int amount) {
        setChristmasMagicMetric(Math.max(0, this.christmasMagicMetric-amount));
    }

    public abstract String makeASound();

    /** Provides a description of the character.
     * 
     * @return class name and character attributes.
    **/

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "Name = '" + getName() + '\'' +
                ", Gender = " + getGender() +
                ", Age = " + getAge() +
                ", Hunger = " + getHungerMetric() +
                ", Tiredness = " + getTirednessMetric() +
                ", isResting = " + isResting() +
                ", isNoisy = " + isNoisy() +
                ", Magic = " + getChristmasMagicMetric() +
                ')';
    }
}