package northpole.model.character;
import northpole.model.ability.FantasticBeing;

/**
 * @author Adam Mankai
 */

/* A snowman that melts when it stays indoors for too long. */

public final class LivingSnowman extends Creature implements FantasticBeing {
    private int timeIndoors = 0;
    private boolean melted = false;
    private static final int MAX_TIME_INDOORS = 3;

    public LivingSnowman(String name, char gender, int age) {
        super(name, gender, age);
    }

    @Override
    public void behaveFantastically() {
        increaseChristmasMagic(20);
    }

    public void stayIndoors() {
        timeIndoors++;
        if (timeIndoors >= MAX_TIME_INDOORS) {
            melt();
        }
    }

    public void leaveIndoors() {
        timeIndoors = 0;
    }

    public void melt() {
        melted = true;
    }

    public boolean isMelted() {
        return melted;
    }

    @Override
    public String makeASound() {
        return "chrrr... il fait tellement chaud ici";
    }
}