package northpole.model.character;
import northpole.model.ability.FantasticBeing;


public final class NorthSpirit extends Creature implements  FantasticBeing {
    public NorthSpirit(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
    }


    @Override
    public String makeASound() {
        return "Whouuuuuu...!";
    }

}