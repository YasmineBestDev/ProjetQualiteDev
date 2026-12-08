package northpole.command;

import northpole.model.building.Cabin;
import northpole.model.building.Cleanliness;
import northpole.model.village.SantaClaus;
import northpole.model.village.SantaVillage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * Unit tests for {@link CleanBuildingCommand}.
 *
 * @author Adam Mankai
 */
class CleanBuildingCommandTest {

    private InputStream originalIn;
    private SantaVillage village;
    private Cabin cabin;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
        village = new SantaVillage(1000.0, 100);
        cabin = new Cabin(50.0, 10);
        cabin.setCleanliness(Cleanliness.BAD);
        village.addBuilding(cabin);
    }

    @AfterEach
    void restoreRealKeyboard() {
        System.setIn(originalIn);
    }

    private CleanBuildingCommand commandWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        return new CleanBuildingCommand(SantaClaus.getInstance(), village, new ConsoleReader());
    }

    @Test
    void executeCleansTheChosenBuilding() {
        commandWithInput("1\n").execute();

        assertNotEquals(Cleanliness.BAD, cabin.getCleanliness());
    }

    @Test
    void executeWithInvalidChoiceCleansNothing() {
        commandWithInput("9\n").execute();

        assertEquals(Cleanliness.BAD, cabin.getCleanliness());
    }
}