package northpole.command;

/**
 * Menu action that Santa Claus can run (Command).
 *
 * @author Adam Mankai
 */

public interface Command {

    void execute();

    String getLabel();
}
