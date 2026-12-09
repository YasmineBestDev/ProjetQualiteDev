package northpole.model.building;

import northpole.model.character.Elf;
import northpole.model.exceptions.CharacterNotAllowedException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Gabriel Gouin
 */
class SantaHouseTest {
    private SantaHouse santaHouse;

    @BeforeEach
    void setUp() {
        santaHouse = SantaHouse.getInstance();
    }

    @Test
    void getInstance_returnsSameSingletonInstance() {
        assertSame(santaHouse, SantaHouse.getInstance());
    }

    @Test
    void constructor_setsExpectedAreaAndCapacity() {
        assertEquals(100.0, santaHouse.getArea());
        assertEquals(0, santaHouse.getCapacity());
    }

    @Test
    void welcomeCharacter_rejectsAnyCharacter() {
        Elf elf = new Elf("Kubrick", 'M', 80);
        assertThrows(CharacterNotAllowedException.class, () -> santaHouse.welcomeCharacter(elf));
    }
}
