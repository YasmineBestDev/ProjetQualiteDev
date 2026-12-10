package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.character.LivingSnowman;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import northpole.model.exceptions.*;

/**
 * Abstract sealed base class representing a building in the North Pole village.
 * Manages capacity, area, cleanliness state, character occupancy, and time progression.
 *
 * @author Gabriel Gouin, Djebir Yasmine
 */
public abstract sealed class Building permits Playground, CandyShop, MagicSchool, ToyShop, PostOffice, WorkShop, ClockTower, Cabin, SantaHouse, Reserve, Enclosure {

    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private int numberOfCharacters;
    private final List<GameCharacter> characters = new ArrayList<>();
    private static final double DIRTY_CHANCE = 0.2;

    /**
     * Creates a North Pole building with the specified area and capacity.
     * Initial cleanliness is set to {@link Cleanliness#GOOD}.
     *
     * @param area     the surface area of the building (must be strictly positive)
     * @param capacity the maximum number of characters allowed inside (must be non-negative)
     * @throws IllegalArgumentException if {@code area <= 0} or {@code capacity < 0}
     */
    protected Building(double area, int capacity) {
        this.area = setValidArea(area);
        this.capacity = setValidCapacity(capacity);
        setCleanliness(Cleanliness.GOOD);
    }

    /**
     * Returns the surface area of the building.
     *
     * @return the building area
     */
    public double getArea() {
        return this.area;
    }

    /**
     * Returns the maximum character capacity of the building.
     *
     * @return the maximum capacity
     */
    public int getCapacity() {
        return this.capacity;
    }

    /**
     * Returns the current cleanliness level of the building.
     *
     * @return the current {@link Cleanliness}
     */
    public Cleanliness getCleanliness() {
        return this.cleanliness;
    }

    /**
     * Returns the number of characters currently inside the building.
     *
     * @return the current occupancy count
     */
    public int getNumberOfCharacters() {
        return this.numberOfCharacters;
    }

    /**
     * Returns an unmodifiable view of the characters currently in the building.
     *
     * @return the list of characters present
     */
    public List<GameCharacter> getCharacters() {
        return Collections.unmodifiableList(characters);
    }

    /**
     * Validates that the given area is strictly positive.
     *
     * @param area the area to validate
     * @return the validated area
     * @throws IllegalArgumentException if {@code area <= 0}
     */
    public final double setValidArea(double area){
        if (area<=0){
            throw new IllegalArgumentException("Indicated area is equal to or below 0.");
        }
        return area;
    }

    /**
     * Validates that the given capacity is non-negative.
     *
     * @param capacity the capacity to validate
     * @return the validated capacity
     * @throws IllegalArgumentException if {@code capacity < 0}
     */
    public final int setValidCapacity(int capacity){
        if (capacity<0){
            throw new IllegalArgumentException("Indicated capacity is below 0.");
        }
        return capacity;
    }

    /**
     * Updates the cleanliness level of the building.
     *
     * @param cleanliness the new cleanliness state (must not be null)
     * @throws IllegalArgumentException if {@code cleanliness} is null
     */
    public void setCleanliness(Cleanliness cleanliness){
        if (cleanliness == null) {
            throw new IllegalArgumentException("Cleanliness cannot be null.");
        }
        this.cleanliness = cleanliness;
    }

    /**
     * Checks that a character can be welcomed, without changing the building.
     * Subclasses add their own rule here, then call super.checkCanWelcome(character).
     *
     * @param character the character to check
     * @throws IllegalArgumentException        if character is null
     * @throws BuildingIsFullException         if building is full
     * @throws CharacterAlreadyExistsException if the character is already in the building
     * @throws CharacterNotAllowedException    if the character type is forbidden in this building
     */
    protected void checkCanWelcome(GameCharacter character) {
        if (character == null) {
            throw new IllegalArgumentException("Cannot welcome an empty object.");
        }
        if (numberOfCharacters == capacity) {
            throw new BuildingIsFullException("Building is full and cannot welcome another character.");
        }
        if (characters.contains(character)) {
            throw new CharacterAlreadyExistsException("Building already contains the specified character.");
        }
    }

    /**
     * Welcomes a character into the building.
     *
     * @param character the character to welcome
     * @throws IllegalArgumentException        if character is null
     * @throws BuildingIsFullException         if building is full
     * @throws CharacterAlreadyExistsException if the character is already in the building
     * @throws CharacterNotAllowedException    if the character is not allowed in this building
     */
    public void welcomeCharacter(GameCharacter character) {
        checkCanWelcome(character);
        characters.add(character);
        numberOfCharacters++;
    }

    /**
     * Tells whether a character can be welcomed, without changing the building.
     *
     * @param character the character to check
     * @return true if the building would accept the character
     */
    public boolean canWelcome(GameCharacter character) {
        try {
            checkCanWelcome(character);
            return true;
        } catch (CharacterNotAllowedException | BuildingIsFullException | CharacterAlreadyExistsException e) {
            return false;
        }
    }

    /**
     * Removes a character from the building.
     *
     * @param character the character to remove
     * @throws CharacterNotFoundException if the character is not in the building
     */
    public void removeCharacter(GameCharacter character) {
        if (!characters.remove(character)) {
            throw new CharacterNotFoundException("The specified character is not present in the building.");
        }
        numberOfCharacters--;
    }

    /**
     * Cleans a building if its empty and not maintained.
     *
     * @throws BuildingIsOccupiedException   if the building is occupied
     * @throws BuildingAlreadyCleanException if the building is already clean
     */
    public void clean() {
        if (numberOfCharacters != 0) {
            throw new BuildingIsOccupiedException("Cannot clean an occupied building.");
        }
        if (cleanliness == Cleanliness.GOOD) {
            throw new BuildingAlreadyCleanException("Cannot clean an already clean building.");
        }
        else {
            cleanliness = Cleanliness.GOOD;
        }
    }

    /**
     * Degrades the cleanliness of the building by one level ({@code GOOD -> CORRECT -> BAD}).
     */
    public void dirty(){
        if (cleanliness == Cleanliness.GOOD){
            cleanliness = Cleanliness.CORRECT;
        } else if (cleanliness == Cleanliness.CORRECT){
            cleanliness = Cleanliness.BAD;
        }
    }

    /**
     * Indicates whether the building is open-air (outdoors).
     * Defaults to {@code false} (closed building).
     *
     * @return {@code true} if the building is open, {@code false} otherwise
     */
    public boolean isOpen() {
        return false;
    }

    /**
     * Returns additional building-specific details for display purposes.
     *
     * @return a formatted string of extra details, or an empty string if none
     */
    public String getDetails() {
        return "";
    }

    /**
     * Advances simulation time by one step: randomly dirties the building, executes building activities,
     * and updates indoor/outdoor exposure for any {@link LivingSnowman} inside.
     *
     * @param random the random generator used for probabilistic events
     */
    public void passTime(Random random){
        if (random.nextDouble() < DIRTY_CHANCE) {
            dirty();
        }
        runActivities();

        for(GameCharacter c: new ArrayList<>(getCharacters())){
            if (c instanceof LivingSnowman snowman){
                if (isOpen()) {
                    snowman.leaveIndoors();
                } else{
                     snowman.stayIndoors();
                    if(snowman.isMelted()){
                        removeCharacter(snowman);
                    }
                }
            }
        }
    }

    /**
     * Executes the activities automatically performed by characters inside this building.
     */
    public abstract void runActivities();

    /**
     * Returns a string representation of the building and its occupants.
     *
     * @return a formatted summary of the building
     */
    @Override
    public String toString() {
        return getClass().getSimpleName() + '(' +
                "area = " + getArea() +
                ", capacity = " + getCapacity() +
                ", cleanliness = " + getCleanliness() +
                ", numberOfCharacters = " + getNumberOfCharacters() +
                ", characters = " + getCharacters().toString() +
                ')';
    }
}
