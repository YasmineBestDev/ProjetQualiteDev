package northpole.model.character;

import northpole.model.food.BasicFood;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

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
        assertEquals(false, character.isResting());
        assertEquals(false, character.isNoisy());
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
        assertEquals(character.toString(), "Reindeer(Name = 'Rudolph', Gender = M, Age = 8, Hunger = 0, Tiredness = 0, isResting = false, isNoisy = false, Magic = 50)");
    }

    @Test
    void constructor_acceptsAccentedName(){
        GameCharacter santa = new Reindeer("Père Noël", 'M', 8);
        assertEquals("Père Noël", santa.getName());
    }

}