package northpole.model.prank;

import northpole.model.character.GameCharacter;

import java.util.List;

/**
 * The state of an elf, which defines how it plays pranks.
 *
 * @author Adam Mankai
 */
public interface ElfState {

    /**
     * Plays a prank, which the witnesses perceive.
     *
     * @param witnesses the characters who perceive the prank
     */
    void prank(Prank prank, List<GameCharacter> witnesses);
}