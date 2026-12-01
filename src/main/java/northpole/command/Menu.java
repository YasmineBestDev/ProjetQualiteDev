package northpole.command;

import java.util.List;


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
            System.out.println("Actions restantes : " + (maxActions - actions));
            for (int i = 0; i < commands.size(); i++) {
                System.out.println((i + 1) + ". " + commands.get(i).getLabel());

            }
            System.out.println("0. Terminer le tour");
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
