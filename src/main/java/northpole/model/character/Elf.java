package northpole.model.character;

import northpole.model.ability.Entertainable;
import northpole.model.ability.FantasticBeing;
import northpole.model.ability.Worker;

public final class Elf extends Humanoid implements Entertainable, Worker, FantasticBeing {

    public Elf(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void entertain() {
    }

    @Override
    public void work() {
    }

    @Override
    public void behaveFantastically() {
    }

    @Override
    public String makeASound() {
        return "Hihihi !";
    }
}
