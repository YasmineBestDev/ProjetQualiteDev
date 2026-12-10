package northpole.command;

import java.util.List;
import northpole.model.colors.*;


/**
 * Menu that let the player direct Santa Claus with a limited number of actions.
 *
 * @author Adam Mankai
 */

public class Menu {

    private final List<Command> commands;
    private final ConsoleReader reader;


    public Menu(List<Command> commands, ConsoleReader reader) {
        this.commands = List.copyOf(commands);
        this.reader = reader;
    }


    public void run(int maxActions) {
        int actions = 0;
        while (actions < maxActions) {
            System.out.println(Colors.YELLOW + "Actions restantes : " + (maxActions - actions) + Colors.RESET);
            for (int i = 0; i < commands.size(); i++) {
                System.out.println(Colors.RED + (i + 1) + ". " + Colors.RESET + commands.get(i).getLabel());

            }
            System.out.println(Colors.RED + "0." + Colors.RESET + " Terminer le tour");
            int choice = reader.readInt("> ");
            if (choice == 0) {
                return;
            } else if (choice >= 1 && choice <= commands.size()) {
                commands.get(choice - 1).execute();
                actions++;
            } else System.out.println("Choix invalide");
        }


    }
}
