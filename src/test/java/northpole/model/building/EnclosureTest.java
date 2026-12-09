package northpole.model.building;

import northpole.model.character.Elf;
import northpole.model.character.Reindeer;
import northpole.model.character.LivingSnowman;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class EnclosureTest {
    private Enclosure openEnclosure;
    private Enclosure closedEnclosure;
    private Reindeer rudolph;
    private Reindeer dasher;
    private LivingSnowman frosty;
    private Elf elf;

    @BeforeEach
    void setUp() {
        openEnclosure = new Enclosure(40.0, 6, true);
        closedEnclosure = new Enclosure(30.0, 4, false);
        rudolph = new Reindeer("Rudolph", 'M', 5);
        dasher = new Reindeer("Dasher", 'M', 6);
        frosty = new LivingSnowman("Frosty", 'M', 2);
        elf = new Elf("Kubrick", 'M', 80);
    }

    @Test
    void isOpen_returnsConfiguredState() {
        assertTrue(openEnclosure.isOpen());
        assertFalse(closedEnclosure.isOpen());
    }

    @Test
    void welcomeCharacter_acceptsSameTypeOfCreatures() {
        openEnclosure.welcomeCharacter(rudolph);
        openEnclosure.welcomeCharacter(dasher);
        assertEquals(2, openEnclosure.getNumberOfCharacters());
    }

    @Test
    void welcomeCharacter_rejectsHumanoids() {
        assertThrows(CharacterNotAllowedException.class, () -> openEnclosure.welcomeCharacter(elf));
    }

    @Test
    void welcomeCharacter_rejectsDifferentCreatureSpecies() {
        openEnclosure.welcomeCharacter(rudolph);
        assertThrows(CharacterNotAllowedException.class, () -> openEnclosure.welcomeCharacter(frosty));
    }

    @Test
    void runActivities_makesCreaturesRest() {
        openEnclosure.welcomeCharacter(rudolph);
        openEnclosure.runActivities();
        assertTrue(rudolph.isResting());
    }

    @Test
    void removeCharacter_makesCreatureBecomeActive() {
        openEnclosure.welcomeCharacter(rudolph);
        openEnclosure.runActivities();
        assertTrue(rudolph.isResting());

        openEnclosure.removeCharacter(rudolph);
        assertFalse(rudolph.isResting());
    }
}
