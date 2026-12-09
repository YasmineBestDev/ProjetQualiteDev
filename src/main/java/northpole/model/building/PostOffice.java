package northpole.model.building;

import northpole.model.ability.Worker;
import northpole.model.character.GameCharacter;
import northpole.model.character.PostmanElf;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class PostOffice extends Building {

    public PostOffice(double area, int capacity){
        super(area, capacity);
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof PostmanElf)) {
            throw new CharacterNotAllowedException("Un bureau de poste n'accueil que des elfes postiers.");
        }
        super.checkCanWelcome(character);
    }

    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof Worker worker) {
                worker.work();
            }
        }
    }
}
