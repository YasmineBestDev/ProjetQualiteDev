package northpole.model.building;

import northpole.model.ability.FantasticBeing;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class MagicSchool extends Building {

    public MagicSchool(double area, int capacity){
        super(area, capacity);
    }
    
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof FantasticBeing)) {
            throw new CharacterNotAllowedException("Une école de magie n'accueille que les créatures fantastiques.");
        }
        super.checkCanWelcome(character);
    }

    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof FantasticBeing being) {
                being.behaveFantastically();
            }
        }
    }
}
