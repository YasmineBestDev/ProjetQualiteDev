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
 * @author Yasmine Djebir
 */
class ToyShopTest {
    private ToyShop toyShop;
    private Elf elf;
    private PostalElf postalElf;
    private ChristmasFairy fairy;
    private Reindeer reindeer;

    @BeforeEach
    void setUp() {
        toyShop = new ToyShop(30.0, 10);
        elf = new Elf("Kubrick", 'M', 80);
        postalElf = new PostalElf("Hermes", 'M', 45);
        fairy = new ChristmasFairy("Layla", 'F', 8);
        reindeer = new Reindeer("Rudolph", 'M', 5);
    }

    @Test
    void welcomeCharacter_acceptsEntertainableHumanoids() {
        toyShop.welcomeCharacter(elf);
        assertEquals(1, toyShop.getNumberOfCharacters());
    }

    @Test
    void welcomeCharacter_rejectsNonEntertainableOrCreatures() {
        assertThrows(CharacterNotAllowedException.class, () -> toyShop.welcomeCharacter(postalElf));
        assertThrows(CharacterNotAllowedException.class, () -> toyShop.welcomeCharacter(fairy));
        assertThrows(CharacterNotAllowedException.class, () -> toyShop.welcomeCharacter(reindeer));
    }

    @Test
    void runActivities_makesEntertainableCharactersEntertain() {
        int initialMagic = elf.getChristmasMagicMetric();
        toyShop.welcomeCharacter(elf);

        toyShop.runActivities();

        assertTrue(elf.getChristmasMagicMetric() > initialMagic);
    }
}
