package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.character.Humanoid;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class Cabin extends Building {

    public Cabin(double area, int capacity){
        super(area, capacity);
    }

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

    @Override
    public void removeCharacter(GameCharacter character) {
        super.removeCharacter(character);
        character.becomeActive();
    }

    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            c.rest();
        }
    }
}
