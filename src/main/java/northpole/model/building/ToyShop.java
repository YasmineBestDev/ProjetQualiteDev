package northpole.model.building;

import northpole.model.ability.Entertainable;
import northpole.model.character.GameCharacter;
import northpole.model.character.Humanoid;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;


/**
 * @author Yasmine Djebir
 */

public final class ToyShop extends Building {

    public ToyShop(double area, int capacity){
        super(area, capacity);
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof Humanoid && character instanceof Entertainable)) {
            throw new CharacterNotAllowedException("Une boutique de jeu n'accueil que les humanoïdes.");
        }
        super.checkCanWelcome(character);
    }

    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof Entertainable entertainable) {
                entertainable.entertain();
            }
        }
    }
}
