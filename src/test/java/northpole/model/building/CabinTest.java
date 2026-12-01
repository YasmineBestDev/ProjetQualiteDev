package northpole.model.building;

import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.Reindeer;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class CabinTest {
    private Cabin cabin;
    private Elf maleElf;
    private Elf secondMaleElf;
    private ChristmasFairy femaleFairy;
    private Reindeer reindeer;

    @BeforeEach
    void setUp() {
        cabin = new Cabin(25.0, 5);
        maleElf = new Elf("Kubrick", 'M', 80);
        secondMaleElf = new Elf("Legolas", 'M', 90);
        femaleFairy = new ChristmasFairy("Layla", 'F', 8);
        reindeer = new Reindeer("Rudolph", 'M', 5);
    }

    @Test
    void welcomeCharacter_acceptsSameGenderHumanoids() {
        cabin.welcomeCharacter(maleElf);
        cabin.welcomeCharacter(secondMaleElf);
        assertEquals(2, cabin.getNumberOfCharacters());
    }

    @Test
    void welcomeCharacter_rejectsCreatures() {
        assertThrows(CharacterNotAllowedException.class, () -> cabin.welcomeCharacter(reindeer));
    }

    @Test
    void welcomeCharacter_rejectsOppositeGender() {
        cabin.welcomeCharacter(maleElf);
        assertThrows(CharacterNotAllowedException.class, () -> cabin.welcomeCharacter(femaleFairy));
    }

    @Test
    void runActivities_makesCharactersRest() {
        cabin.welcomeCharacter(maleElf);
        cabin.runActivities();
        assertTrue(maleElf.isResting());
    }

    @Test
    void removeCharacter_makesCharacterBecomeActive() {
        cabin.welcomeCharacter(maleElf);
        cabin.runActivities();
        assertTrue(maleElf.isResting());

        cabin.removeCharacter(maleElf);
        assertFalse(maleElf.isResting());
    }
}
