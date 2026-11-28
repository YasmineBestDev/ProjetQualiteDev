package northpole.model.character;

import northpole.model.ability.Entertainable;

public final class VisitingChild extends Humanoid implements Entertainable {
    public VisitingChild(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void entertain() {
    }

    @Override
    public String makeASound() {
        return "Père Noel !!!!";
    }

}