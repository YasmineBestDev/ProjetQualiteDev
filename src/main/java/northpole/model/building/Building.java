package northpole.model.building;

import northpole.model.ability.Worker;
import northpole.model.character.GameCharacter;
import northpole.model.character.LivingSnowman;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import northpole.model.exceptions.*;

/**
 * @author Gabriel Gouin, Djebir Yasmine
 */

/* A building of the NorthPole village. */

public abstract sealed class Building permits Playground, CandyShop, MagicSchool, ToyShop, PostOffice, WorkShop, ClockTower, Cabin, SantaHouse, Reserve, Enclosure {

    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private int numberOfCharacters;
    private final List<GameCharacter> characters = new ArrayList<>();
    private static final double DIRTY_CHANCE = 0.2;


    /**
     * Creates a Northpole Building, with the following attributes :
     * 
     * @param area
     * @param capacity
     */

    protected Building(double area, int capacity) {
        this.area = setValidArea(area);
        this.capacity = setValidCapacity(capacity);
        setCleanliness(Cleanliness.GOOD);
    }

    public double getArea() {
        return this.area;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public Cleanliness getCleanliness() {
        return this.cleanliness;
    }

    public int getNumberOfCharacters() {
        return this.numberOfCharacters;
    }

    public List<GameCharacter> getCharacters() {
        return Collections.unmodifiableList(characters);
    }

    public final double setValidArea(double area){
        if (area<=0){
            throw new IllegalArgumentException("Indicated area is equal to or below 0.");
        }
        return area;
    }

    public final int setValidCapacity(int capacity){
        if (capacity<0){
            throw new IllegalArgumentException("Indicated capacity is below 0.");
        }
        return capacity;
    }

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
     * @throws IllegalArgumentException if character is null
     * @throws BuildingIsFullException if building is full
     * @throws CharacterAlreadyExistsException if the character is already in the building
     **/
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
     * @throws IllegalArgumentException if character is null
     * @throws BuildingIsFullException if building is full
     * @throws CharacterAlreadyExistsException if the character is already in the building
     **/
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
     * @param character
     * @throws IllegalStateException if the character is not in the building
     **/

    public void removeCharacter(GameCharacter character) {
        if (!characters.remove(character)) {
            throw new CharacterNotFoundException("The specified character is not present in the building.");
        }
        numberOfCharacters--;
    }

    /**
     * Cleans a building if its empty and not maintained.
     * 
     * @throws IllegalStateException if the building is occupied
     * @throws BuildingAlreadyCleanException if the building is already clean
     **/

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


    public void dirty(){
        if (cleanliness == Cleanliness.GOOD){
            cleanliness = Cleanliness.CORRECT;
        } else if (cleanliness == Cleanliness.CORRECT){
            cleanliness = Cleanliness.BAD;
        }
    }

    public boolean isOpen() {
        return false;
    }

    public String getDetails() {
        return "";
    }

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

    public abstract void runActivities();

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
