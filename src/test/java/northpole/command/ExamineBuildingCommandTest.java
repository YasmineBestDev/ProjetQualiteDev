package northpole.command;

import northpole.model.building.Cabin;
import northpole.model.village.SantaClaus;
import northpole.model.village.SantaVillage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link ExamineBuildingCommand}.
 *
 * @author Adam Mankai
 */
class ExamineBuildingCommandTest {

    private InputStream originalIn;
    private SantaVillage village;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
        village = new SantaVillage(1000.0, 100);
        village.addBuilding(new Cabin(50.0, 10));
    }

    @AfterEach
    void restoreRealKeyboard() {
        System.setIn(originalIn);
    }

    private ExamineBuildingCommand commandWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        return new ExamineBuildingCommand(SantaClaus.getInstance(), village, new ConsoleReader());
    }

    @Test
    void labelIsExamineABuilding() {
        assertEquals("Examiner un bâtiment", commandWithInput("1\n").getLabel());
    }

    @Test
    void executeWithValidChoiceDoesNotFail() {
        ExamineBuildingCommand command = commandWithInput("1\n");

        assertDoesNotThrow(command::execute);
    }

    @Test
    void executeWithInvalidChoiceDoesNotFail() {
        ExamineBuildingCommand command = commandWithInput("9\n");

        assertDoesNotThrow(command::execute);
    }
}