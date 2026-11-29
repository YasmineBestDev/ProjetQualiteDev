package northpole.model.character;

import northpole.model.ability.Entertainable;

/**
 * @author Adam Mankai
 */

/* A child visiting the village */

public final class VisitingChild extends Humanoid implements Entertainable {
    public VisitingChild(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void entertain() {
        increaseChristmasMagic(5);
    }

    @Override
    public String makeASound() {
        return "Père Noel !!!!";
    }

    /** Double the magic of the Visiting child*/
    @Override
    public void increaseChristmasMagic(int amount) {
        super.increaseChristmasMagic(amount * 2);
    }
}