package northpole.model.building;

import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.Reindeer;
import northpole.model.character.VisitingChild;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * @author Adam Mankai
 */
class BuildingCanWelcomeTest {

    @Test
    void playgroundAcceptsElfAndRefusesReindeer() {
        Playground playground = new Playground(100.0, 10);

        assertTrue(playground.canWelcome(new Elf("Legolas", 'M', 300)));
        assertFalse(playground.canWelcome(new Reindeer("Rudolph", 'M', 8)));
    }

    @Test
    void canWelcomeDoesNotChangeBuilding() {
        Playground playground = new Playground(100.0, 10);

        playground.canWelcome(new Elf("Legolas", 'M', 300));

        assertEquals(0, playground.getNumberOfCharacters());
    }

    @Test
    void cabinRefusesCharacterOfDifferentGender() {
        Cabin cabin = new Cabin(50.0, 10);
        cabin.welcomeCharacter(new Elf("Legolas", 'M', 300));

        assertTrue(cabin.canWelcome(new VisitingChild("Gabou", 'M', 9)));
        assertFalse(cabin.canWelcome(new ChristmasFairy("Ryna", 'F', 40)));
    }

    @Test
    void fullBuildingRefusesNewCharacter() {
        Playground playground = new Playground(100.0, 1);
        playground.welcomeCharacter(new Elf("Legolas", 'M', 300));

        assertFalse(playground.canWelcome(new Elf("Buddy", 'M', 30)));
    }

    @Test
    void alreadyPresentCharacterIsRefused() {
        Playground playground = new Playground(100.0, 10);
        Elf legolas = new Elf("Legolas", 'M', 300);
        playground.welcomeCharacter(legolas);

        assertFalse(playground.canWelcome(legolas));
    }

    @Test
    void welcomeCharacterRefusesWhatCanWelcomeRefuses() {
        Playground playground = new Playground(100.0, 10);
        Reindeer rudolph = new Reindeer("Rudolph", 'M', 8);

        assertFalse(playground.canWelcome(rudolph));
        assertThrows(CharacterNotAllowedException.class, () -> playground.welcomeCharacter(rudolph));
    }
}