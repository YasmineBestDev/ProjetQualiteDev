package northpole.model.village;

import northpole.model.building.Cabin;
import northpole.model.character.Elf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests of the magic total and of the game status of the village.
 *
 * @author Adam Mankai
 */
class SantaVillageMagicTest {

    private SantaVillage village;
    private Cabin cabin;

    @BeforeEach
    void setUp() {
        village = new SantaVillage(1000, 10);
        cabin = new Cabin(50, 4);
        village.addBuilding(cabin);
    }

    @Test
    void villageWithoutCharactersHasNoMagic() {
        assertEquals(0, village.getTotalMagic());
    }

    @Test
    void totalMagicIsTheSumOfTheCharactersMagic() {
        Elf first = new Elf("Alba", 'M', 20);
        Elf second = new Elf("Bruno", 'M', 20);
        cabin.welcomeCharacter(first);
        cabin.welcomeCharacter(second);
        first.setChristmasMagicMetric(30);
        second.setChristmasMagicMetric(50);
        assertEquals(80, village.getTotalMagic());
    }

    @Test
    void villageWithoutMagicIsLost() {
        assertEquals(GameStatus.LOST, village.getStatus());
    }
}