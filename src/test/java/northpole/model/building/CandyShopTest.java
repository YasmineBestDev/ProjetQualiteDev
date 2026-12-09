package northpole.model.building;

import northpole.model.character.Elf;
import northpole.model.food.BasicFood;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class CandyShopTest {
    private Reserve reserve;
    private CandyShop candyShop;
    private Elf elf;

    @BeforeEach
    void setUp() {
        reserve = new Reserve(15.0, 50);
        candyShop = new CandyShop(20.0, 10, reserve);
        elf = new Elf("Kubrick", 'M', 80);
    }

    @Test
    void constructor_rejectsNullReserve() {
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(20.0, 10, null));
    }

    @Test
    void runActivities_feedsHungryActiveCharacterWhenFoodAvailable() {
        reserve.addFood(BasicFood.BISCUITS, 5);
        elf.setHungerMetric(20);
        int initialHunger = elf.getHungerMetric();

        candyShop.welcomeCharacter(elf);
        candyShop.runActivities();

        assertTrue(elf.getHungerMetric() < initialHunger);
    }

    @Test
    void runActivities_doesNotFeedRestingCharacter() {
        reserve.addFood(BasicFood.BISCUITS, 5);
        elf.setHungerMetric(20);
        elf.rest();
        int initialHunger = elf.getHungerMetric();

        candyShop.welcomeCharacter(elf);
        candyShop.runActivities();

        assertEquals(initialHunger, elf.getHungerMetric());
    }
}
