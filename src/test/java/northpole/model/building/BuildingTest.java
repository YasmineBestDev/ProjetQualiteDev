package northpole.model.building;

import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.BuildingAlreadyCleanException;
import northpole.model.exceptions.BuildingIsFullException;
import northpole.model.exceptions.BuildingIsOccupiedException;
import northpole.model.exceptions.CharacterAlreadyExistsException;
import northpole.model.exceptions.CharacterNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Djebir Yasmine, Gabriel Gouin
 */
class BuildingTest {
    private Reserve reserve;
    private Building candyshop;
    private Building smallCabin;
    private GameCharacter elf;
    private GameCharacter fairy;

    @BeforeEach
    void setUp() {
        reserve = new Reserve(10.0, 100);
        candyshop = new CandyShop(5.0, 9, reserve);
        smallCabin = new Cabin(5.0, 1);
        elf = new Elf("Kubrick", 'M', 80);
        fairy = new ChristmasFairy("Ryna", 'F', 40);
    }

    @Test
    void constructor_setsDefaultValues() {
        assertEquals(5.0, candyshop.getArea());
        assertEquals(9, candyshop.getCapacity());
        assertEquals(Cleanliness.GOOD, candyshop.getCleanliness());
        assertEquals(0, candyshop.getNumberOfCharacters());
        assertEquals(Collections.emptyList(), candyshop.getCharacters());
        assertFalse(candyshop.isOpen());
    }

    @Test
    void setValidArea_rejectsValue0() {
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(0, 9, reserve));
    }

    @Test
    void setValidArea_rejectsNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(-5.0, 9, reserve));
    }

    @Test
    void setValidCapacity_acceptsValue0() {
        Building emptyCapacityBuilding = new CandyShop(5.0, 0, reserve);
        assertEquals(0, emptyCapacityBuilding.getCapacity());
    }

    @Test
    void setValidCapacity_rejectsNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new CandyShop(5.0, -2, reserve));
    }

    @Test
    void setCleanliness_rejectsNullValue() {
        assertThrows(IllegalArgumentException.class, () -> candyshop.setCleanliness(null));
    }

    @Test
    void welcomeCharacter_rejectsNullCharacter() {
        assertThrows(IllegalArgumentException.class, () -> candyshop.welcomeCharacter(null));
    }

    @Test
    void welcomeCharacter_rejectsCharacterWhenBuildingIsFull() {
        smallCabin.welcomeCharacter(elf);
        assertThrows(BuildingIsFullException.class, () -> smallCabin.welcomeCharacter(new Elf("Albus", 'M', 50)));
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
    void clean_rejectsAnOccupiedBuilding() {
        candyshop.welcomeCharacter(fairy);
        assertThrows(BuildingIsOccupiedException.class, () -> candyshop.clean());
    }

    @Test
    void clean_rejectsABuildingThatIsAlreadyClean() {
        candyshop.setCleanliness(Cleanliness.GOOD);
        assertThrows(BuildingAlreadyCleanException.class, () -> candyshop.clean());
    }

    @Test
    void clean_cleansTheBuilding() {
        candyshop.setCleanliness(Cleanliness.BAD);
        candyshop.clean();
        assertEquals(Cleanliness.GOOD, candyshop.getCleanliness());
    }

    @Test
    void isOpen_returnsFalseByDefault() {
        assertFalse(candyshop.isOpen());
    }

    @Test
    void toString_givesAccurateDescription() {
        assertEquals(
                "CandyShop(area = 5.0, capacity = 9, cleanliness = GOOD, numberOfCharacters = 0, characters = [])",
                candyshop.toString()
        );
    }
}