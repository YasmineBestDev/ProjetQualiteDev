package northpole.model.building;

import northpole.model.character.ChristmasFairy;
import northpole.model.character.Elf;
import northpole.model.character.PostmanElf;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class PlaygroundTest {
    private Playground playground;
    private Elf elf;
    private ChristmasFairy fairy;
    private PostmanElf postmanElf;

    @BeforeEach
    void setUp() {
        playground = new Playground(50.0, 15);
        elf = new Elf("Kubrick", 'M', 80);
        fairy = new ChristmasFairy("Layla", 'F', 8);
        postmanElf = new PostmanElf("Hermes", 'M', 45);
    }

    @Test
    void isOpen_alwaysReturnsTrue() {
        assertTrue(playground.isOpen());
    }

    @Test
    void welcomeCharacter_acceptsEntertainableAndFantasticCharacters() {
        playground.welcomeCharacter(elf);
        playground.welcomeCharacter(fairy);
        assertEquals(2, playground.getNumberOfCharacters());
    }

    @Test
    void welcomeCharacter_rejectsNonEntertainableAndNonFantasticCharacters() {
        assertThrows(CharacterNotAllowedException.class, () -> playground.welcomeCharacter(postmanElf));
    }

    @Test
    void runActivities_triggersEntertainmentAndFantasticBehavior() {
        int initialElfMagic = elf.getChristmasMagicMetric();
        int initialFairyMagic = fairy.getChristmasMagicMetric();

        playground.welcomeCharacter(elf);
        playground.welcomeCharacter(fairy);
        playground.runActivities();

        assertTrue(elf.getChristmasMagicMetric() > initialElfMagic);
        assertTrue(fairy.getChristmasMagicMetric() > initialFairyMagic);
    }
}
