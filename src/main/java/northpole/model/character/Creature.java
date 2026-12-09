package northpole.model.character;

/**
 * @author Adam Mankai
 */

/* A living being of the village that is not a humanoid. */

public abstract sealed class Creature extends GameCharacter
        permits Reindeer, Werewolf, LivingSnowman, NorthSpirit {

    protected Creature(String name, char gender, int age) {
        super(name, gender, age);
    }
}
