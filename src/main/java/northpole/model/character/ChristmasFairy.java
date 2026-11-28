package northpole.model.character;

import northpole.model.ability.FantasticBeing;
import northpole.model.ability.Worker;

public final class ChristmasFairy extends Humanoid implements Worker, FantasticBeing {
    public ChristmasFairy(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void work() {
    }

    @Override
    public void behaveFantastically() {
    }

    @Override
    public String makeASound() {
        return "Cling Cling !";
    }

}