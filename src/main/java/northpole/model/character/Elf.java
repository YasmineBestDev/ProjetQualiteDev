package northpole.model.character;

import northpole.model.ability.Entertainable;
import northpole.model.ability.FantasticBeing;
import northpole.model.ability.Worker;
import northpole.model.prank.ElfState;
import northpole.model.prank.NormalState;
import northpole.model.prank.Prank;
import northpole.model.prank.PranksterState;

import java.util.List;

/**
 * @author Adam Mankai
 */

/* A playful elf of the village. */

public final class Elf extends Humanoid implements Entertainable, Worker, FantasticBeing {
    private ElfState state = new NormalState();

    /**
     * Create an elf with a name, a gender and an age.
     */
    public Elf(String name, char gender, int age) {
        super(name, gender, age);
    }

    /**
     * An elf that entertain himself
     */
    @Override
    public void entertain() {
        increaseChristmasMagic(5);
    }

    /**
     * Make the elf work and gain magic
     */
    @Override
    public void work() {
        increaseChristmasMagic(5);
    }

    /**
     * Makes the elf behave Fantastically and gain magic
     */
    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    /**
     * An Elf that makes a noise
     */
    @Override
    public String makeASound() {
        return "Hihihi !";
    }

    public void becomePrankster() {
        state = new PranksterState();
    }

    public void becomeNormal() {
        state = new NormalState();
    }

    /**
     * Plays a prank according to the current state of the elf.
     *
     * @param prank     the prank played
     * @param witnesses the characters who perceive the prank
     */

    public void playPrank(Prank prank, List<GameCharacter> witnesses) {
        state.prank(prank, witnesses);
    }
}
