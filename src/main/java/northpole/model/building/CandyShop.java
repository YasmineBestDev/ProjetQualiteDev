package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.food.BasicFood;
import northpole.model.food.Food;

import java.util.ArrayList;

/**
 * Confectionery building where non-resting characters can eat food drawn from an associated {@link Reserve}.
 *
 * @author Yasmine Djebir, Gabriel Gouib
 */
public final class CandyShop extends Building {

    private static final Food FOOD_SERVED = BasicFood.BISCUITS;
    private final Reserve reserve;

    /**
     * Creates a candy shop linked to a food reserve.
     *
     * @param area     the surface area of the candy shop
     * @param capacity the maximum character capacity
     * @param reserve  the food reserve supplying the shop (must not be null)
     * @throws IllegalArgumentException if {@code reserve} is null
     */
    public CandyShop(double area, int capacity, Reserve reserve) {
        super(area, capacity);
        if (reserve == null) {
            throw new IllegalArgumentException("Une confiserie a besoin d'une réserve.");
        }
        this.reserve = reserve;
    }

    /**
     * Feeds hungry, active characters inside the shop if food is available in the reserve.
     */
    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (!c.isResting() && c.getHungerMetric() > 0 && reserve.takeFood(FOOD_SERVED)) {
                c.eat(FOOD_SERVED);
            }
        }
    }
}
