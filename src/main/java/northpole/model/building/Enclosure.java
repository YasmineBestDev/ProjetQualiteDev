package northpole.model.building;

import northpole.model.character.Creature;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * Enclosure building (open or closed) welcoming a single species of {@link Creature} at a time to rest.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class Enclosure extends Building {

    private final boolean open;

    /**
     * Creates an enclosure with the specified area, capacity, and open-air status.
     *
     * @param area     the surface area of the enclosure
     * @param capacity the maximum number of creatures allowed
     * @param open     {@code true} if the enclosure is open-air, {@code false} if enclosed
     */
    public Enclosure(double area, int capacity, boolean open){
        super(area, capacity);
        this.open = open;
    }

    /**
     * Indicates whether the enclosure is open-air.
     *
     * @return {@code true} if open, {@code false} otherwise
     */
    @Override
    public boolean isOpen() {
        return open;
    }

    /**
     * Ensures only {@link Creature} instances of the exact same class as existing occupants may enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is not a creature or differs in type from current occupants
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null) {
            if (!(character instanceof Creature)) {
                throw new CharacterNotAllowedException("Un enclos n'accueille que des créatures.");
            }
            if (!getCharacters().isEmpty()
                    && getCharacters().get(0).getClass() != character.getClass()) {
                throw new CharacterNotAllowedException("Un enclos n'accueille qu'un type de créature à la fois.");
            }
        }
        super.checkCanWelcome(character);
    }

    /**
     * Removes a creature from the enclosure and sets its state back to active.
     *
     * @param character the creature to remove
     */
    @Override
    public void removeCharacter(GameCharacter character) {
        super.removeCharacter(character);
        character.becomeActive();
    }

    /**
     * Makes all creatures inside the enclosure rest.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            c.rest();
        }
    }
}
