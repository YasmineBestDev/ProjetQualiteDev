
package northpole.model.village;

import northpole.model.building.Building;
import northpole.model.building.Cabin;
import northpole.model.character.Elf;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.BuildingIsFullException;
import northpole.model.exceptions.CharacterNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SantaClausTest {

    private SantaClaus santa;
    private Building from;
    private Building to;
    private GameCharacter character;

    @BeforeEach
    void setUp() {
        santa = SantaClaus.getInstance();
        from = new Cabin(50.0, 10);
        to = new Cabin(50.0, 10);
        character = new Elf("Legolas", 'M', 300);
    }


    @Test
    void getInstanceAlwaysReturnsTheSame() {
        SantaClaus first = SantaClaus.getInstance();
        SantaClaus second = SantaClaus.getInstance();

        assertSame(first, second);
    }

    @Test
    void transferMovesTheCharacter() {
        from.welcomeCharacter(character);

        santa.transfer(character, from, to);

        assertTrue(to.getCharacters().contains(character));
        assertFalse(from.getCharacters().contains(character));
    }

    @Test
    void transferThrowsIfCharacterIsNotInOriginalBuilding() {
        assertThrows(CharacterNotFoundException.class, () -> santa.transfer(character, from, to));
    }


    /** Checks that a failed transfer to a full building leaves the character where it was. */
    @Test
    void transferKeepsTheCharacterIfDestinationIsFull() {
        Building newBuilding = new Cabin(50.0, 1);
        newBuilding.welcomeCharacter(new Elf("Gabou", 'M', 140));
        from.welcomeCharacter(character);

        assertThrows(BuildingIsFullException.class,
                () -> santa.transfer(character, from, newBuilding));

        assertTrue(from.getCharacters().contains(character));
    }
}