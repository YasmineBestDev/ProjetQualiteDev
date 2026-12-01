package northpole.model.building;

import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.PostalElf;
import northpole.model.character.Reindeer;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class WorkShopTest {
    private WorkShop workShop;
    private Elf elf;
    private ChristmasFairy fairy;
    private PostalElf postalElf;
    private Reindeer reindeer;

    @BeforeEach
    void setUp() {
        workShop = new WorkShop(45.0, 12);
        elf = new Elf("Kubrick", 'M', 80);
        fairy = new ChristmasFairy("Layla", 'F', 8);
        postalElf = new PostalElf("Hermes", 'M', 45);
        reindeer = new Reindeer("Rudolph", 'M', 5);
    }

    @Test
    void welcomeCharacter_acceptsElvesAndChristmasFairies() {
        workShop.welcomeCharacter(elf);
        workShop.welcomeCharacter(fairy);
        assertEquals(2, workShop.getNumberOfCharacters());
    }

    @Test
    void welcomeCharacter_rejectsPostalElvesAndCreatures() {
        assertThrows(CharacterNotAllowedException.class, () -> workShop.welcomeCharacter(postalElf));
        assertThrows(CharacterNotAllowedException.class, () -> workShop.welcomeCharacter(reindeer));
    }

    @Test
    void runActivities_makesWorkersWork() {
        int initialElfMagic = elf.getChristmasMagicMetric();
        int initialFairyMagic = fairy.getChristmasMagicMetric();

        workShop.welcomeCharacter(elf);
        workShop.welcomeCharacter(fairy);
        workShop.runActivities();

        assertTrue(elf.getChristmasMagicMetric() > initialElfMagic);
        assertTrue(fairy.getChristmasMagicMetric() > initialFairyMagic);
    }
}
