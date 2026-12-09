package northpole.model.character;
import northpole.model.ability.FantasticBeing;

/**
 * @author Adam Mankai
 */

/* A wolf of the spirit of the North. */

public final class NorthSpirit extends Creature implements FantasticBeing {
    public NorthSpirit(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }
    
    @Override
    public String makeASound() {
        return "Whouuuuuu...!";
    }

}