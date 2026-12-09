package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class SantaHouse extends Building {

    private static final double AREA = 100.0;
    private static final SantaHouse INSTANCE = new SantaHouse();

    private SantaHouse() {
        super(AREA, 0);
    }

    public static SantaHouse getInstance() {
        return INSTANCE;
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        throw new CharacterNotAllowedException("La maison du père noël n'accueil pas de personnages.");
    }
    
    public void runActivities(){}
}
