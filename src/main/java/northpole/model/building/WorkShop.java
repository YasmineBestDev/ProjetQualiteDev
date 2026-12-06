package northpole.model.building;

import northpole.model.ability.Worker;
import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class WorkShop extends Building {

    public WorkShop(double area, int capacity){
        super(area, capacity);
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof Elf || character instanceof ChristmasFairy)) {
            throw new CharacterNotAllowedException("Un atelier n'accueil que des lutins et des fées de Noël.");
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
