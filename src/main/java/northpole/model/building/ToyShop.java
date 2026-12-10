package northpole.model.building;

import northpole.model.ability.Entertainable;
import northpole.model.character.GameCharacter;
import northpole.model.character.Humanoid;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * Entertainment building reserved for {@link Humanoid} characters implementing {@link Entertainable}.
 *
 * @author Yasmine Djebir
 */
public final class ToyShop extends Building {

    /**
     * Creates a toy shop with the specified area and capacity.
     *
     * @param area     the surface area of the toy shop
     * @param capacity the maximum number of characters allowed
     */
    public ToyShop(double area, int capacity){
        super(area, capacity);
    }

    /**
     * Ensures that only characters that are both {@link Humanoid} and {@link Entertainable} can enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is not an entertainable humanoid
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof Humanoid && character instanceof Entertainable)) {
            throw new CharacterNotAllowedException("Une boutique de jeu n'accueil que les humanoïdes.");
        }
        super.checkCanWelcome(character);
    }

    /**
     * Entertains all {@link Entertainable} occupants inside the toy shop during the simulation tick.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof Entertainable entertainable) {
                entertainable.entertain();
            }
        }
    }
}
