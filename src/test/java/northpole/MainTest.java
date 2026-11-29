package northpole;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link Main} class.
 */

class MainTest {

    @Test
    void mainRunsWithoutError() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}