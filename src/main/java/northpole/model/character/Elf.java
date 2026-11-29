package northpole.model.character;

import northpole.model.ability.Entertainable;
import northpole.model.ability.FantasticBeing;
import northpole.model.ability.Worker;

/**
 * @author Adam Mankai
 */

/* A playful elf of the village. */

public final class Elf extends Humanoid implements Entertainable, Worker, FantasticBeing {
    /** Create an elf with a name, a gender and an age. */
    public Elf(String name, char gender, int age) {
        super(name, gender, age);
    }
    /** An elf that entertain himself*/
    @Override
    public void entertain() {
        increaseChristmasMagic(5);
    }

    /** Make the elf work and gain magic*/
    @Override
    public void work() {
        increaseChristmasMagic(5);
    }

    /** Makes the elf behave Fantastically and gain magic*/
    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    /** An Elf that makes a noise*/
    @Override
    public String makeASound() {
        return "Hihihi !";
    }
}
