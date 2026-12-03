package northpole.command;

import northpole.model.building.Building;
import northpole.model.building.Cabin;
import northpole.model.village.SantaVillage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

/**
 * Unit tests for {@link ConsoleReader}.
 *
 * @author Adam Mankai
 */
class ConsoleReaderTest {

    private InputStream originalIn;

    @BeforeEach
    void keepRealKeyboard() {
        originalIn = System.in;
    }

    @AfterEach
    void restoreRealKeyboard() {
        System.setIn(originalIn);
    }

    private ConsoleReader readerWithInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        return new ConsoleReader();
    }

    @Test
    void readIntReturnsTheTypedNumber() {
        ConsoleReader reader = readerWithInput("3\n");

        assertEquals(3, reader.readInt("> "));
    }

    @Test
    void readIntReturnsMinusOneIfInputIsNotANumber() {
        ConsoleReader reader = readerWithInput("abc\n");

        assertEquals(-1, reader.readInt("> "));
    }

    @Test
    void chooseBuildingReturnsTheChosenBuilding() {
        SantaVillage village = new SantaVillage(1000.0, 100);
        Building cabin = new Cabin(50.0, 10);
        village.addBuilding(cabin);
        ConsoleReader reader = readerWithInput("1\n");

        assertSame(cabin, reader.chooseBuilding(village, "> "));
    }

    @Test
    void chooseBuildingReturnsNullIfChoiceIsInvalid() {
        SantaVillage village = new SantaVillage(1000.0, 100);
        village.addBuilding(new Cabin(50.0, 10));
        ConsoleReader reader = readerWithInput("9\n");

        assertNull(reader.chooseBuilding(village, "> "));
    }
}