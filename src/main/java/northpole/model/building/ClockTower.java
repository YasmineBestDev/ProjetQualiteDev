package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.exceptions.CharacterNotAllowedException;

import java.time.LocalTime;
import java.util.List;

/**
 * Singleton building that tracks the total Christmas magic across the village and displays the current time.
 * Cannot welcome any characters.
 *
 * @author Yasmine Djebir, Gabriel Gouin
 */
public final class ClockTower extends Building {

    private static final double AREA = 20.0;
    private static final ClockTower INSTANCE = new ClockTower();

    /**
     * Private constructor enforcing the singleton pattern with a fixed area and zero capacity.
     */
    private ClockTower() {
        super(AREA, 0);
    }

    /**
     * Returns the unique instance of the {@code ClockTower}.
     *
     * @return the singleton clock tower instance
     */
    public static ClockTower getInstance() {
        return INSTANCE;
    }

    /**
     * Computes the total Christmas magic metric across all characters in the given buildings.
     *
     * @param buildings the list of buildings in the village
     * @return the sum of Christmas magic points of all characters
     */
    public int getTotalMagic(List<Building> buildings) {
        int total = 0;
        for (Building building : buildings) {
            for (GameCharacter c : building.getCharacters()) {
                total += c.getChristmasMagicMetric();
            }
        }
        return total;
    }

    /**
     * Returns the current local time formatted as {@code HH:mm}.
     *
     * @return the current time string
     */
    public String getTime() {
        return LocalTime.now().withSecond(0).withNano(0).toString();
    }

    /**
     * Always denies entry since the clock tower cannot welcome characters.
     *
     * @param character the character attempting to enter
     * @throws CharacterNotAllowedException always thrown
     */
    @Override
    protected void checkCanWelcome(GameCharacter character) {
        throw new CharacterNotAllowedException("The clock tower welcomes no character.");
    }

    /**
     * Performs no character activities as the clock tower is always empty.
     */
    @Override
    public void runActivities() {}
}
