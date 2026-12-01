package northpole.model.building;

import northpole.model.character.Elf;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class ClockTowerTest {
    private ClockTower clockTower;

    @BeforeEach
    void setUp() {
        clockTower = ClockTower.getInstance();
    }

    @Test
    void getInstance_returnsSameSingletonInstance() {
        assertSame(clockTower, ClockTower.getInstance());
    }

    @Test
    void welcomeCharacter_rejectsAnyCharacter() {
        Elf elf = new Elf("Kubrick", 'M', 80);
        assertThrows(CharacterNotAllowedException.class, () -> clockTower.welcomeCharacter(elf));
    }

    @Test
    void getTotalMagic_sumsMagicOfAllCharactersInBuildings() {
        Cabin cabin = new Cabin(20.0, 5);
        Elf elf = new Elf("Kubrick", 'M', 80);

        cabin.welcomeCharacter(elf);
        int expectedMagic = elf.getChristmasMagicMetric();

        assertEquals(expectedMagic, clockTower.getTotalMagic(List.of(clockTower, cabin)));
    }

    @Test
    void getTime_returnsFormattedTime() {
        assertNotNull(clockTower.getTime());
        assertTrue(clockTower.getTime().matches("\\d{2}:\\d{2}"));
    }
}
