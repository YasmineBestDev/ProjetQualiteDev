package northpole.model.building;

import northpole.model.ability.Entertainable;
import northpole.model.ability.FantasticBeing;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * Open-air playground welcoming {@link Entertainable} and {@link FantasticBeing} characters.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class Playground extends Building {

    /**
     * Creates an open-air playground with the specified area and capacity.
     *
     * @param area     the surface area of the playground
     * @param capacity the maximum character capacity
     */
    public Playground(double area, int capacity){
        super(area, capacity);
    }

    /**
     * Always returns {@code true} because a playground is an open-air area.
     *
     * @return {@code true}
     */
    @Override
    public boolean isOpen() {
        return true;
    }

    /**
     * Ensures that only {@link Entertainable} or {@link FantasticBeing} characters can enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is neither entertainable nor a fantastic being
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof Entertainable || character instanceof FantasticBeing)) {
            throw new CharacterNotAllowedException("Une aire de jeu n'accueille que les personnages divertissables ou fantastiques.");
        }
        super.checkCanWelcome(character);
    }

    /**
     * Entertains occupants and triggers fantastic behavior where applicable.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof Entertainable entertainable) {
                entertainable.entertain();
            }
            if (c instanceof FantasticBeing being) {
                being.behaveFantastically();
            }
        }
    }
}
