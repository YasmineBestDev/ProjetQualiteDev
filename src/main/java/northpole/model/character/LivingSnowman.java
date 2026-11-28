package northpole.model.character;
import northpole.model.ability.FantasticBeing;

/**
 * @author Adam Mankai
 */
public final class LivingSnowman extends Creature implements  FantasticBeing {
    public LivingSnowman(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    @Override
    public String makeASound() {
        return "chrrr... il fait tellement chaud ici";
    }

}