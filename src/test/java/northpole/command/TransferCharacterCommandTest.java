package northpole.command;

import northpole.model.building.Cabin;
import northpole.model.character.Elf;
import northpole.model.village.SantaClaus;
import northpole.model.village.SantaVillage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link TransferCharacterCommand}.
 *
 * @author Adam Mankai
 */
class TransferCharacterCommandTest {

    private InputStream originalIn;
    private SantaVillage village;
    private Cabin emptyCabin;
    private Cabin fullCabin;
    private Elf elf;

    @BeforeEach
    void setUp() {
        originalIn = System.in;
        village = new SantaVillage(1000.0, 100);
        emptyCabin = new Cabin(50.0, 10);
        fullCabin = new Cabin(50.0, 10);
        village.addBuilding(emptyCabin);
        village.addBuilding(fullCabin);
        elf = new Elf("Alba", 'M', 20);
        fullCabin.welcomeCharacter(elf);
    }

    @AfterEach
    void restoreRealKeyboard() {
        System.setIn(originalIn);
    }

    private TransferCharacterCommand commandWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        return new TransferCharacterCommand(SantaClaus.getInstance(), village, new ConsoleReader());
    }

    @Test
    void labelIsTransferACharacter() {
        assertEquals("Transférer un personnage ! ", commandWithInput("1\n").getLabel());
    }

    @Test
    void executeMovesTheCharacterToTheChosenBuilding() {
        commandWithInput("2\n1\n1\n").execute();

        assertEquals(1, emptyCabin.getNumberOfCharacters());
        assertEquals(0, fullCabin.getNumberOfCharacters());
    }

    @Test
    void executeWithInvalidDepartureMovesNobody() {
        commandWithInput("9\n").execute();

        assertEquals(1, fullCabin.getNumberOfCharacters());
    }

    @Test
    void executeWithInvalidCharacterMovesNobody() {
        commandWithInput("2\n9\n").execute();

        assertEquals(1, fullCabin.getNumberOfCharacters());
        assertEquals(0, emptyCabin.getNumberOfCharacters());
    }
}