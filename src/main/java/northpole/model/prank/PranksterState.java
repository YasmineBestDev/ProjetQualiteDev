package northpole.model.prank;

import northpole.model.character.GameCharacter;
import northpole.model.character.Humanoid;
import northpole.model.character.Creature;

import java.util.List;
/**
 * An elf that does prank, not doing any pranks
 *
 * @author Adam Mankai
 */

public final class PranksterState implements ElfState {

    /**
     * Does a prank, because a prankster elf does prank.
     *
     * @param witnesses the characters who would perceive the prank
     */
    @Override
    public void prank(Prank prank, List<GameCharacter> witnesses) {
        for (GameCharacter witness : witnesses) {
            if (witness instanceof Humanoid) {
                witness.increaseChristmasMagic(prank.getPrankIntensity());
            }
            else if (witness instanceof Creature) {
                witness.decreaseChristmasMagic(prank.getPrankIntensity());
            }

        }

    }
}
