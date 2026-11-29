package northpole.model.building;

import northpole.model.character.*;
import northpole.model.character.GameCharacter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;
import northpole.model.exceptions.*;

import java.util.Collections;

/**
 * @author Djebir Yasmine, Gabriel Gouin
 */

class BuildingTest {
    Building candyshop;
    Building clocktower;
    GameCharacter elf;
    GameCharacter fairy;

    @BeforeEach
    void setUp(){
        candyshop = new CandyShop(5.0,9);
        elf = new Elf("Kubrick", 'M', 80);
        fairy = new ChristmasFairy("Ryna", 'F', 40);
        clocktower = new ClockTower(5.0,1);
    }

    @Test
    void constructor_setsDefaultValues(){
        assertEquals(5.0, candyshop.getArea());
        assertEquals(9, candyshop.getCapacity());
        assertEquals(Cleanliness.GOOD, candyshop.getCleanliness());
        assertEquals(0, candyshop.getNumberOfCharacters());
        assertEquals(Collections.emptyList(), candyshop.getCharacters());
    }

    @Test
    void setValidArea_rejectsValue0(){
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(0,9));
    }

    @Test
    void setValidArea_rejectsNegativeValue(){
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(-5.0,9));
    }

    @Test
    void setValidCapacity_rejectsValue0(){
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(5.0,0));
    }

    @Test
    void setValidCapacity_rejectsNegativeValue(){
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(5.0,-2));
    }

    @Test
    void setCleanliness_rejectsNullValue(){
        assertThrows(IllegalArgumentException.class, () -> candyshop.setCleanliness(null));
    }

    @Test
    void welcomeCharacter_rejectsNullCharacter(){
        assertThrows(IllegalArgumentException.class, () -> candyshop.welcomeCharacter(null));
    }

    @Test
    void welcomeCharacter_rejectsCharacterWhenBuildingIsFull(){
        clocktower.welcomeCharacter(elf);
        assertThrows(BuildingIsFullException.class, () -> clocktower.welcomeCharacter(fairy));
    }

    @Test
    void welcomeCharacter_rejectsTheSameCharacterTwice() {
        candyshop.welcomeCharacter(elf);
        assertThrows(CharacterAlreadyExistsException.class, () -> candyshop.welcomeCharacter(elf));
    }

    @Test
    void welcomeCharacter_addsACharacter() {
        candyshop.welcomeCharacter(elf);
        assertEquals(1, candyshop.getNumberOfCharacters());
        assertTrue(candyshop.getCharacters().contains(elf));
    }

    @Test
    void removeCharacter_rejectsACharacterWhoIsNotInside() {
        assertThrows(CharacterNotFoundException.class, () -> candyshop.removeCharacter(elf));
    }

    @Test
    void removeCharacter_removesTheCharacter() {
        candyshop.welcomeCharacter(elf);
        candyshop.removeCharacter(elf);
        assertEquals(0, candyshop.getNumberOfCharacters());
        assertFalse(candyshop.getCharacters().contains(elf));
    }

    @Test
    void clean_rejectsAnOccupiedBuilding(){
        candyshop.welcomeCharacter(fairy);
        assertThrows(BuildingIsOccupiedException.class, () -> candyshop.clean());
    }

    @Test
    void clean_rejectsABuildingThatIsAlreadyClean() {
        candyshop.setCleanliness(Cleanliness.GOOD);
        assertThrows(BuildingAlreadyCleanException.class, () -> candyshop.clean());
    }

    @Test
    void clean_cleansTheBuilding(){
        candyshop.setCleanliness(Cleanliness.BAD);
        candyshop.clean();
        assertEquals(Cleanliness.GOOD, candyshop.getCleanliness());
    }

    @Test
    void toString_givesAccurateDescription(){
        assertEquals(candyshop.toString(), "CandyShop(area = 5.0, capacity = 9, cleanliness = GOOD, numberOfCharacters = 0, characters = [])");
    }
}