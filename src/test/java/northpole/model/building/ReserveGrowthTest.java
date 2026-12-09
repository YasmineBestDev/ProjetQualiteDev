package northpole.model.building;

import northpole.model.food.BasicFood;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests of the stock growth of the reserve.
 *
 * @author Adam Mankai
 */
class ReserveGrowthTest {

    private Reserve reserve;

    @BeforeEach
    void setUp() {
        reserve = new Reserve(50, 1000);
        reserve.addFood(BasicFood.BISCUITS, 10);
    }

    private static Random fixedRandom(double value) {
        return new Random() {
            @Override
            public double nextDouble() {
                return value;
            }
        };
    }

    @Test
    void stockGrowsWhenRandomIsLow() {
        reserve.passTime(fixedRandom(0.0));
        assertEquals(13, reserve.getStock(BasicFood.BISCUITS));
    }

    @Test
    void stockStaysTheSameWhenRandomIsHigh() {
        reserve.passTime(fixedRandom(0.99));
        assertEquals(10, reserve.getStock(BasicFood.BISCUITS));
    }
}