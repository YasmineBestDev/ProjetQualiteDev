package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

/**
 * Singleton building representing Santa Claus's house in the North Pole village.
 * Cannot welcome any characters and performs no automated character activities.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class SantaHouse extends Building {

    private static final double AREA = 100.0;
    private static final SantaHouse INSTANCE = new SantaHouse();

    /**
     * Private constructor enforcing the singleton pattern with a fixed area and zero capacity.
     */
    private SantaHouse() {
        super(AREA, 0);
    }

    /**
     * Returns the unique instance of {@code SantaHouse}.
     *
     * @return the singleton Santa's house instance
     */
    public static SantaHouse getInstance() {
        return INSTANCE;
    }

    /**
     * Always denies entry since Santa's house cannot welcome any characters.
     *
     * @param character the character attempting to enter
     * @throws CharacterNotAllowedException always thrown
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        throw new CharacterNotAllowedException("La maison du père noël n'accueil pas de personnages.");
    }

    /**
     * Performs no character activities as Santa's house is always unoccupied.
     */
    public void runActivities(){}
}
