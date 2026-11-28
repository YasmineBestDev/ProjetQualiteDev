package northpole.model.character;

import northpole.model.ability.Worker;
/**
 * @author Adam Mankai
 */
public final class PostmanElf extends Humanoid implements Worker {
    public PostmanElf(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void work() {
        increaseChristmasMagic(5);
    }

    @Override
    public String makeASound() {
        return "Bonjour!  Courrier !";
    }

}
