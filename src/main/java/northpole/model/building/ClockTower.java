package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.time.LocalTime;
import java.util.List;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */

public final class ClockTower extends Building {

    private static final double AREA = 20.0;
    private static final ClockTower INSTANCE = new ClockTower();

    private ClockTower() {
        super(AREA, 0);
    }

    public static ClockTower getInstance() {
        return INSTANCE;
    }

    public int getTotalMagic(List<Building> buildings) {
        int total = 0;
        for (Building building : buildings) {
            for (GameCharacter c : building.getCharacters()) {
                total += c.getChristmasMagicMetric();
            }
        }
        return total;
    }

    public String getTime() {
        return LocalTime.now().withSecond(0).withNano(0).toString();
    }

    @Override
    protected void checkCanWelcome(GameCharacter character) {
        throw new CharacterNotAllowedException("The clock tower welcomes no character.");
    }

    @Override
    public void runActivities() {}
}
