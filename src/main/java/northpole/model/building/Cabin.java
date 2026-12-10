package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.character.Humanoid;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * Dormitory cabin allowing {@link Humanoid} characters of the same gender to rest.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class Cabin extends Building {

    /**
     * Creates a dormitory cabin with the specified area and capacity.
     *
     * @param area     the surface area of the cabin
     * @param capacity the maximum number of humanoids allowed
     */
    public Cabin(double area, int capacity){
        super(area, capacity);
    }

    /**
     * Ensures that only {@link Humanoid} characters of the same gender as existing occupants can enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is not a humanoid or does not match the cabin's gender
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null) {
            if (!(character instanceof Humanoid)) {
                throw new CharacterNotAllowedException("Un chalet n'accueille que des humanoïdes.");
            }
            if (!getCharacters().isEmpty()
                    && getCharacters().get(0).getGender() != character.getGender()) {
                throw new CharacterNotAllowedException("Un chalet ne peut pas être mixte.");
            }
        }
        super.checkCanWelcome(character);
    }

    /**
     * Removes a character from the cabin and sets their state back to active.
     *
     * @param character the character to remove
     */
    @Override
    public void removeCharacter(GameCharacter character) {
        super.removeCharacter(character);
        character.becomeActive();
    }

    /**
     * Makes all occupants rest during the simulation tick.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            c.rest();
        }
    }
}
