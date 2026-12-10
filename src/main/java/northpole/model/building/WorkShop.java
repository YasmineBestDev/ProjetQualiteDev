package northpole.model.building;

import northpole.model.ability.Worker;
import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.util.ArrayList;

/**
 * Manufacturing workshop reserved exclusively for {@link Elf} and {@link ChristmasFairy} characters.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class WorkShop extends Building {

    /**
     * Creates a workshop with the specified area and capacity.
     *
     * @param area     the surface area of the workshop
     * @param capacity the maximum number of workers allowed
     */
    public WorkShop(double area, int capacity){
        super(area, capacity);
    }

    /**
     * Ensures that only {@link Elf} or {@link ChristmasFairy} characters can enter.
     *
     * @param character the character to check
     * @throws CharacterNotAllowedException if the character is neither an elf nor a Christmas fairy
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        if (character != null && !(character instanceof Elf || character instanceof ChristmasFairy)) {
            throw new CharacterNotAllowedException("Un atelier n'accueil que des lutins et des fées de Noël.");
        }
        super.checkCanWelcome(character);
    }

    /**
     * Makes all {@link Worker} occupants perform their crafting duties during the simulation tick.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (c instanceof Worker worker) {
                worker.work();
            }
        }
    }
}
