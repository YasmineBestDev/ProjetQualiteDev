package northpole.model.character;

import northpole.model.food.BasicFood;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * @author Adam Mankai
 */
class GameCharacterTest {

    @Test
    void moveIncreasesHungerAndTiredness() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        elf.move();
        assertEquals(5, elf.getHungerMetric());
        assertEquals(5, elf.getTirednessMetric());
    }

    @Test
    void restingCharacterDoesNotMove() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        elf.rest();
        elf.move();
        assertEquals(0, elf.getHungerMetric());
        assertEquals(0, elf.getTirednessMetric());
    }

    @Test
    void eatReducesHunger() {
        GameCharacter elf = new Elf("kubrick", 'M', 30);
        for (int i = 0; i < 10; i++) {
            elf.move();
        }
        elf.eat(BasicFood.BISCUITS);
        assertEquals(40, elf.getHungerMetric());
    }

    @Test
    void eatDoNotGoBelowZero() {
        GameCharacter elf = new Elf("kubrick", 'M', 80);
        elf.eat(BasicFood.OATMEAL);
        assertEquals(0, elf.getHungerMetric());
    }

    @Test
    void restingCharacterDoesNotEat() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        for (int i = 0; i < 4; i++) {
            elf.move();
        }
        elf.rest();
        elf.eat(BasicFood.BISCUITS);
        assertEquals(20, elf.getHungerMetric());
    }

    @Test
    void increaseChristmasMagic() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        elf.increaseChristmasMagic(10);
        assertEquals(60, elf.getChristmasMagicMetric());
    }

    @Test
    void increaseChristmasMagicStopAtItsMax() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        elf.increaseChristmasMagic(100);
        assertEquals(100, elf.getChristmasMagicMetric());
    }

    @Test
    void decreaseChristmasMagic() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        elf.decreaseChristmasMagic(20);
        assertEquals(30, elf.getChristmasMagicMetric());
    }

    @Test
    void decreaseChristmasMagicStopAt0() {
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        elf.decreaseChristmasMagic(100);
        assertEquals(0, elf.getChristmasMagicMetric());
    }

}