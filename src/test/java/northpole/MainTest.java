package northpole;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 * Unit tests for the {@link Main} class.
 *
 * @author Adam Mankai
 */

/** Replaces the keyboard with a fake input ("0") so
 *  that the menu quits and the test
 *  does not wait for the player. */

class MainTest {

    @Test
    void mainRunsWithoutError() {
        InputStream originalIn = System.in;
        System.setIn(new ByteArrayInputStream("0\n".repeat(20).getBytes()));
        try {
            assertDoesNotThrow(() -> Main.main(new String[0]));
        } finally {
            System.setIn(originalIn);
        }
    }
}