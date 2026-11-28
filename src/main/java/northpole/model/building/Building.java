package northpole.model.building;

import northpole.model.character.GameCharacter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A building of the Santa Claus village.
 */

public abstract class Building {
    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private int numberOfCharacters;
    private final List<GameCharacter> characters = new ArrayList<>();


    /**
     * Creates a building with an area and a capacity.
     */


    protected Building(double area, int capacity) {
        if (area <= 0) {
            throw new IllegalArgumentException("L'aire doit être positive, ici : " + area);
        }
        this.area = area;

        if (capacity < 0) {
            throw new IllegalArgumentException("La capacité ne doit pas être négative, ici : " + capacity);
        }
        this.capacity = capacity;

        cleanliness = Cleanliness.GOOD;

    }

    public double getArea() {
        return area;
    }

    public int getCapacity() {
        return capacity;
    }

    public Cleanliness getCleanliness() {
        return cleanliness;
    }

    public List<GameCharacter> getCharacters() {
        return Collections.unmodifiableList(characters);
    }

    public int getNumberOfCharacters() { return numberOfCharacters; }

    /**
     * return True if the building is ready to accept the character.
     */

    public boolean canAccept(GameCharacter c) {
        return c != null
                && numberOfCharacters < capacity
                && !characters.contains(c);
    }

    /**
     * Add the character if canAccept return true.
     */

    public void welcome(GameCharacter c) {
        if (!canAccept(c)) {
            throw new IllegalStateException("Impossible d'accepter le personnage");
        }
        characters.add(c);
        numberOfCharacters++;
    }

    /**
     * Remove the character from the building.
     */


    public void leave(GameCharacter c) {
        if (!characters.remove(c)) {
            throw new IllegalStateException("Le personnage n'est pas dans le bâtiment");
        }
        numberOfCharacters--;
    }

    public boolean isOpen() {
        return false;
    }

    /**
     * Return True if the building is ready to be cleaned(no character inside and a cleanliness of BAD or CORRECT).
     */


    public boolean canBeMaintained() {
        return numberOfCharacters == 0 && cleanliness != Cleanliness.GOOD;
    }

    /**
     * Put the cleanliness to GOOD if the canBeMaintained return True.
     */

    public void clean() {
        if (!canBeMaintained()) {
            throw new IllegalStateException("Impossible de nettoyer : " + getClass().getSimpleName());
        }
        cleanliness = Cleanliness.GOOD;
    }

    public abstract void runActivities();

    @Override
    public String toString() {
        return getClass().getSimpleName() + " {" +
                "area=" + area +
                ", capacity=" + capacity +
                ", cleanliness=" + cleanliness +
                ", numberOfCharacters=" + numberOfCharacters +
                ", characters=" + characters +
                '}';
    }
}
