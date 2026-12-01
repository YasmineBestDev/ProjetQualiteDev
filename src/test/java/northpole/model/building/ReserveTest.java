package northpole.model.building;

import northpole.model.character.Elf;
import northpole.model.exceptions.CharacterNotAllowedException;
import northpole.model.food.BasicFood;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class ReserveTest {
    private Reserve reserve;

    @BeforeEach
    void setUp() {
        reserve = new Reserve(15.0, 10);
    }

    @Test
    void constructor_rejectsNonPositiveMaxQuantity() {
        assertThrows(IllegalArgumentException.class, () -> new Reserve(15.0, 0));
        assertThrows(IllegalArgumentException.class, () -> new Reserve(15.0, -5));
    }

    @Test
    void addFood_addsUpToMaxQuantity() {
        reserve.addFood(BasicFood.BISCUITS, 6);
        assertEquals(6, reserve.getStock(BasicFood.BISCUITS));

        reserve.addFood(BasicFood.BISCUITS, 8);
        assertEquals(10, reserve.getStock(BasicFood.BISCUITS));
    }

    @Test
    void addFood_rejectsNullFoodOrNonPositiveQuantity() {
        assertThrows(IllegalArgumentException.class, () -> reserve.addFood(null, 5));
        assertThrows(IllegalArgumentException.class, () -> reserve.addFood(BasicFood.BISCUITS, 0));
        assertThrows(IllegalArgumentException.class, () -> reserve.addFood(BasicFood.BISCUITS, -2));
    }

    @Test
    void takeFood_decrementsStockAndReturnsFalseWhenEmpty() {
        assertFalse(reserve.takeFood(BasicFood.BISCUITS));

        reserve.addFood(BasicFood.BISCUITS, 1);
        assertTrue(reserve.takeFood(BasicFood.BISCUITS));
        assertEquals(0, reserve.getStock(BasicFood.BISCUITS));
        assertFalse(reserve.takeFood(BasicFood.BISCUITS));
    }

    @Test
    void welcomeCharacter_rejectsAnyCharacter() {
        Elf elf = new Elf("Kubrick", 'M', 80);
        assertThrows(CharacterNotAllowedException.class, () -> reserve.welcomeCharacter(elf));
    }
}
