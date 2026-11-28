package northpole.model.character;
import northpole.model.ability.FantasticBeing;


public final class Werewolf extends Creature implements  FantasticBeing {
    public Werewolf(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
    }

    @Override
    public String makeASound() {
        return "AOUUUUUUU !!";
    }
}