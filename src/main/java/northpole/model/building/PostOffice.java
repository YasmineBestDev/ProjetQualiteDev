package northpole.model.building;

import northpole.model.ability.Worker;
import northpole.model.character.GameCharacter;
import northpole.model.character.PostmanElf;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * Workplace reserved exclusively for {@link PostmanElf} characters.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class PostOffice extends Building {

    /**
     * Creates a post office with the specified area and capacity.
     *
     * @param area     the surface area of the post office
     * @param capacity the maximum number of postman elves allowed
     */
    public PostOffice(double area, int capacity){
        super(area, capacity);
    }

    /**
     * Ensures that only {@link PostmanElf} characters can enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is not a {@link PostmanElf}
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof PostmanElf)) {
            throw new CharacterNotAllowedException("Un bureau de poste n'accueil que des elfes postiers.");
        }
        super.checkCanWelcome(character);
    }

    /**
     * Makes all {@link Worker} occupants perform their postal duties.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof Worker worker) {
                worker.work();
            }
        }
    }
}
