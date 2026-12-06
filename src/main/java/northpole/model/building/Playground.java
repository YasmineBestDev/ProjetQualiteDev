package northpole.model.building;

import northpole.model.ability.Entertainable;
import northpole.model.ability.FantasticBeing;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class Playground extends Building {

    public Playground(double area, int capacity){
        super(area, capacity);
    }

    public boolean isOpen() {
        return true;
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof Entertainable || character instanceof FantasticBeing)) {
            throw new CharacterNotAllowedException("Une aire de jeu n'accueille que les personnages divertissables ou fantastiques.");
        }
        super.checkCanWelcome(character);
    }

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
