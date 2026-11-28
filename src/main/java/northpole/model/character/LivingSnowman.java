package northpole.model.character;
import northpole.model.ability.FantasticBeing;


public final class LivingSnowman extends Creature implements  FantasticBeing {
    public LivingSnowman(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
    }

    @Override
    public String makeASound() {
        return "chrrr... il fait tellement chaud ici";
    }

}