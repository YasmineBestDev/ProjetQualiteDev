package northpole.model.building;

import northpole.model.character.Creature;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class Enclosure extends Building {

    public Enclosure(double area, int capacity){
        super(area, capacity);
        this.open = open;
    }

    public boolean isOpen() {
        return open;
    }

    @Override
    public void welcomeCharacter(GameCharacter character) {
        if (character != null) {
            if (!(character instanceof Creature)) {
                throw new CharacterNotAllowedException("An enclosure only welcomes creatures.");
            }
            if (!getCharacters().isEmpty()
                    && getCharacters().get(0).getClass() != character.getClass()) {
                throw new CharacterNotAllowedException("An enclosure welcomes one type of creature at a time.");
            }
        }
        super.welcomeCharacter(character);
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
