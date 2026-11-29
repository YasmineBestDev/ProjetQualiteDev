package northpole.model.prank;

import northpole.model.character.GameCharacter;

import java.util.List;

/**
 * An elf that is normal, not doing any pranks
 *
 * @author Adam Mankai
 */
public final class NormalState implements ElfState {
    /**
     * Does nothing, because a normal elf plays no prank.
     *
     * @param witnesses the characters who would perceive the prank
     */
    @Override
    public void prank(Prank prank, List<GameCharacter> witnesses) {

    }
}
