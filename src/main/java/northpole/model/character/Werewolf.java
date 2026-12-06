package northpole.model.character;
import northpole.model.ability.FantasticBeing;

/**
 * @author Adam Mankai
 */

/* A wolf in human's clothing. */

public final class Werewolf extends Creature implements  FantasticBeing {

    private String location;

    public Werewolf(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    @Override
    public String makeASound() {
        return "AOUUUUUUU !!";
    }
}