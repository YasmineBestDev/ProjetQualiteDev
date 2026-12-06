package northpole.model.building;

import northpole.model.character.Creature;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class Enclosure extends Building {

    private final boolean open;

    public Enclosure(double area, int capacity, boolean open){
        super(area, capacity);
        this.open = open;
    }

    @Override
    public boolean isOpen() {
        return open;
    }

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
