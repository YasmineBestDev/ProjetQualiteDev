package northpole.command;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit tests for {@link Menu}.
 *
 * @author Adam Mankai
 */
class MenuTest {

    private InputStream originalIn;

    /** A fake command that counts how many times it has been executed. */
    private static class CountingCommand implements Command {
        private int executions;

        @Override
        public void execute() {
            executions++;
        }

        @Override
        public String getLabel() {
            return "Test";
        }
    }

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
    void runStopsIfUserChoosesZero() {
        CountingCommand command = new CountingCommand();
        Menu menu = new Menu(List.of(command), readerWithInput("0\n"));

        menu.run(3);

        assertEquals(0, command.executions);
    }

    @Test
    void runExecutesTheChosenCommand() {
        CountingCommand command = new CountingCommand();
        Menu menu = new Menu(List.of(command), readerWithInput("1\n0\n"));

        menu.run(3);

        assertEquals(1, command.executions);
    }

    @Test
    void runStopsWhenMaxActionsIsReached() {
        CountingCommand command = new CountingCommand();
        Menu menu = new Menu(List.of(command), readerWithInput("1\n1\n1\n"));

        menu.run(2);

        assertEquals(2, command.executions);
    }
}