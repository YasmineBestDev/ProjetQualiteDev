package northpole.model.character;

import northpole.model.ability.Worker;

public final class PostmanElf extends Humanoid implements Worker {
    public PostmanElf(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void work() {
    }

    @Override
    public String makeASound() {
        return "Bonjour!  Courrier !";
    }

}
