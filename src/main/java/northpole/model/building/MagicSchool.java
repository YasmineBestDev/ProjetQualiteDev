package northpole.model.building;

import northpole.model.ability.FantasticBeing;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * School building reserved for {@link FantasticBeing} characters to freely express their magical nature.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class MagicSchool extends Building {

    /**
     * Creates a magic school with the specified area and capacity.
     *
     * @param area     the surface area of the school
     * @param capacity the maximum character capacity
     */
    public MagicSchool(double area, int capacity){
        super(area, capacity);
    }
    
    /**
     * Ensures that only characters implementing {@link FantasticBeing} can enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is not a {@link FantasticBeing}
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof FantasticBeing)) {
            throw new CharacterNotAllowedException("Une école de magie n'accueille que les créatures fantastiques.");
        }
        super.checkCanWelcome(character);
    }

    /**
     * Triggers fantastic behavior for every occupant inside the magic school.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof FantasticBeing being) {
                being.behaveFantastically();
            }
        }
    }
}
