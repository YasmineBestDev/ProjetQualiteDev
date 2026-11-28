package northpole.model.building;

import northpole.model.character.GameCharacter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Building {
    private final double area;
    private final int capacity;
    private Cleanliness cleanliness;
    private int numberOfCharacters;
    private final List<GameCharacter> characters = new ArrayList<>();

    protected Building(double area, int capacity) {
        if (area <= 0) {
            throw new IllegalArgumentException("area must be positive, got " + area);
        }
        this.area = area;

        if (capacity < 0) {
            throw new IllegalArgumentException("capacity must not be negative, got " + capacity);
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

    public boolean canAccept(GameCharacter c) {
        return c != null
                && numberOfCharacters < capacity
                && !characters.contains(c);
    }

    public void welcome(GameCharacter c) {
        if (!canAccept(c)) {
            throw new IllegalStateException("cannot accept this character");
        }
        characters.add(c);
        numberOfCharacters++;
    }

    public void leave(GameCharacter c) {
        if (!characters.remove(c)) {
            throw new IllegalStateException("the character is not in the building");
        }
        numberOfCharacters--;
    }

    public boolean isOpen() {
        return false;
    }

    public boolean canBeMaintained() {
        return numberOfCharacters == 0 && cleanliness != Cleanliness.GOOD;
    }

    public void clean() {
        if (!canBeMaintained()) {
            throw new IllegalStateException("cannot clean " + getClass().getSimpleName());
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
