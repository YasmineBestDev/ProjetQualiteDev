package northpole.model.building;

import northpole.model.character.ChristmasFairy;
import northpole.model.character.PostmanElf;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class MagicSchoolTest {
    private MagicSchool magicSchool;
    private ChristmasFairy fairy;
    private PostmanElf postmanElf;

    @BeforeEach
    void setUp() {
        magicSchool = new MagicSchool(35.0, 8);
        fairy = new ChristmasFairy("Layla", 'F', 8);
        postmanElf = new PostmanElf("Hermes", 'M', 45);
    }

    @Test
    void welcomeCharacter_acceptsFantasticBeings() {
        magicSchool.welcomeCharacter(fairy);
        assertEquals(1, magicSchool.getNumberOfCharacters());
    }

    @Test
    void welcomeCharacter_rejectsNonFantasticBeings() {
        assertThrows(CharacterNotAllowedException.class, () -> magicSchool.welcomeCharacter(postmanElf));
    }

    @Test
    void runActivities_makesFantasticBeingsBehaveFantastically() {
        int initialMagic = fairy.getChristmasMagicMetric();
        magicSchool.welcomeCharacter(fairy);

        magicSchool.runActivities();

        assertTrue(fairy.getChristmasMagicMetric() > initialMagic);
    }
}
