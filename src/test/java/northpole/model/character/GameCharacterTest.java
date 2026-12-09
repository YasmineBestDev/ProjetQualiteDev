package northpole.model.character;

import northpole.model.food.BasicFood;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir / Mankai Adam
 */

class GameCharacterTest {
    private GameCharacter character;

    @BeforeEach
    void setUp(){
        character = new Reindeer("Rudolph", 'M', 8);
    }

    @Test
    void constructor_setsDefaultValues(){
        assertEquals("Rudolph", character.getName());
        assertEquals('M', character.getGender());
        assertEquals(8, character.getAge());
        assertEquals(0, character.getHungerMetric());
        assertEquals(0, character.getTirednessMetric());
        assertFalse(character.isResting());
        assertFalse(character.isNoisy());
        assertEquals(50, character.getChristmasMagicMetric());
    }

    @Test
    void setValidName_rejectsEmptyName(){
        assertThrows(IllegalArgumentException.class, () -> character.setValidName(""));
    }

    @Test
    void setValidName_rejectsSpecialCharacters(){
        assertThrows(IllegalArgumentException.class, () -> character.setValidName("]é=05s8"));
    }

    @Test 
    void setValidAge_rejectsNegativeAge(){
        assertThrows(IllegalArgumentException.class, () -> character.setValidAge(-5));
    }

    @Test
    void setValidGender_rejectsInvalidGender(){
        assertThrows(IllegalArgumentException.class, () -> character.setValidGender('P'));
    }

    @Test
    void setHungerMetric_rejectsNegativeHunger(){
        assertThrows(IllegalArgumentException.class, () -> character.setHungerMetric(-45));
    }

    @Test
    void setTirednessMetric_rejectsNegativeTiredness(){
        assertThrows(IllegalArgumentException.class, () -> character.setTirednessMetric(-54));
    }

    @Test
    void setChristmasMagicMetric_rejectsNegativeChristmasMagic(){
        assertThrows(IllegalArgumentException.class, () -> character.setChristmasMagicMetric(-72));
    }

    @Test
    void eat_whenResting_throwsException(){
        character.rest();
        assertThrows(IllegalStateException.class, () -> character.eat(BasicFood.BISCUITS));
    }

    @Test
    void eat_decreasesHunger(){
        character.setHungerMetric(70);
        character.eat(BasicFood.BISCUITS); // Biscuits' nutritional value is 10
        assertEquals(character.getHungerMetric(),60);
    }

    @Test
    void move_whenResting_throwsException(){
        character.rest();
        assertThrows(IllegalStateException.class, () -> character.move());
    }

    @Test
    void move_wearsOutCharacter(){
        character.setTirednessMetric(20);
        character.move();
        assertEquals(character.getTirednessMetric(),23);
    }

    @Test
    void move_makesCharacterHungry(){
        character.setHungerMetric(20);
        character.move();
        assertEquals(character.getHungerMetric(),23);
    }

    @Test
    void increaseChristmasMagic_increasesMagic(){
        character.setChristmasMagicMetric(60);
        character.increaseChristmasMagic(10);
        assertEquals(character.getChristmasMagicMetric(), 70);
    }

    @Test
    void decreaseChristmasMagic_decreasesMagic(){
        character.setChristmasMagicMetric(60);
        character.decreaseChristmasMagic(10);
        assertEquals(character.getChristmasMagicMetric(), 50);
    }

    @Test
    void increaseChristmasMagic_doesNotGoBeyond100(){
        character.setChristmasMagicMetric(100);
        character.increaseChristmasMagic(10);
        assertEquals(character.getChristmasMagicMetric(), 100);
    }

    @Test
    void decreaseChristmasMagic_doesNotGoBelow0(){
        character.setChristmasMagicMetric(0);
        character.decreaseChristmasMagic(10);
        assertEquals(character.getChristmasMagicMetric(), 0);
    }

    @Test
    void toString_providesAccurateDescription(){
        assertEquals(character.toString(), "Reindeer(name = 'Rudolph', gender = M, age = 8, hunger = 0, tiredness = 0, isResting = false, isNoisy = false, magic = 50)");
    }

    @Test
    void constructor_acceptsAccentedName(){
        GameCharacter santa = new Reindeer("Père Noël", 'M', 8);
        assertEquals("Père Noël", santa.getName());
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
    void passTime_increasesHungerWhenTheDrawIsLow(){
        character.passTime(fixedRandom(0.0));
        assertEquals(5, character.getHungerMetric());
    }

    @Test
    void passTime_increasesTirednessWhenTheDrawIsLow(){
        character.passTime(fixedRandom(0.0));
        assertEquals(5, character.getTirednessMetric());
    }

    @Test
    void passTime_changesNothingWhenTheDrawIsHigh(){
        character.passTime(fixedRandom(0.99));
        assertEquals(0, character.getHungerMetric());
        assertEquals(0, character.getTirednessMetric());
        assertFalse(character.isNoisy());
    }

    @Test
    void passTime_doesNotGoBeyond100(){
        character.setHungerMetric(98);
        character.passTime(fixedRandom(0.0));
        assertEquals(100, character.getHungerMetric());
    }

    @Test
    void passTime_makesCharacterNoisyThenSilent(){
        character.passTime(fixedRandom(0.0));
        assertTrue(character.isNoisy());
        character.passTime(fixedRandom(0.99));
        assertFalse(character.isNoisy());
    }

    @Test
    void passTimeAffamePerdDeLaMagie() {
        GameCharacter rudolph = new Reindeer("Rudolph", 'M', 8);
        Random alwaysHungry = fixedRandom(0.0);

        for (int i = 0; i < 10; i++) {
            rudolph.passTime(alwaysHungry);
        }

        assertTrue(rudolph.getChristmasMagicMetric() < 50);
    }

    @Test
    void passTimeNonAffameNePerdPasDeMagie() {
        GameCharacter rudolph = new Reindeer("Rudolph", 'M', 8);
        Random neverHungry = fixedRandom(0.99);

        for (int i = 0; i < 10; i++) {
            rudolph.passTime(neverHungry);
        }

        assertEquals(50, rudolph.getChristmasMagicMetric());
    }

    @Test
    void getSummaryDecritLePersonnage() {
        GameCharacter rudolph = new Reindeer("Rudolph", 'M', 8);

        assertEquals("Rudolph (Reindeer) | faim 0 | fatigue 0 | magie 50", rudolph.getSummary());
    }


}