package northpole.model.building;

import northpole.model.character.GameCharacter;
import northpole.model.food.BasicFood;
import northpole.model.food.Food;

import java.util.ArrayList;

/**
 * @author Yasmine Djebir, Gabriel Gouib
 */

public final class CandyShop extends Building {

    private static final Food FOOD_SERVED = BasicFood.BISCUITS;
    private final Reserve reserve;

    public CandyShop(double area, int capacity, Reserve reserve) {
        super(area, capacity);
        if (reserve == null) {
            throw new IllegalArgumentException("Une confiserie a besoin d'une réserve.");
        }
        this.reserve = reserve;
    }

    @Override
    public void runActivities() {
        for (GameCharacter c : new ArrayList<>(getCharacters())) {
            if (!c.isResting() && c.getHungerMetric() > 0 && reserve.takeFood(FOOD_SERVED)) {
                c.eat(FOOD_SERVED);
            }
        }
    }
}
