package northpole.model.food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * @author Adam Mankai
 */

class FoodTest {

    @Test
    void basicFoodHasPositiveNutritionalValue() {
        for (BasicFood food : BasicFood.values()) {
            assertTrue(food.getNutritionalValue() > 0);
        }
    }

    @Test
    void sweetCanBeUsedAsFood() {
        Food food = Sweet.CANDY;
        assertEquals(15, food.getNutritionalValue());
    }
}