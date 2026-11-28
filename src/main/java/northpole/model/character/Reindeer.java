package northpole.model.character;
/**
 * @author Adam Mankai
 */
public final class Reindeer extends Creature  {
    public Reindeer(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public String makeASound() {
        return "Dring Dring !";
    }
}