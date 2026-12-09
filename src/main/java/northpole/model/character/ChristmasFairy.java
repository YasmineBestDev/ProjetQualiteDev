package northpole.model.character;

import northpole.model.ability.FantasticBeing;
import northpole.model.ability.Worker;

/**
 * @author Adam Mankai
 */

/* A Northpole fairy. */

public final class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {
    public ChristmasFairy(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void work() {
        increaseChristmasMagic(5);
    }

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    @Override
    public String makeASound() {
        return "Cling Cling !";
    }

}