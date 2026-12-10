package northpole.command;

import java.util.List;
import northpole.model.colors.*;

/**
 * Menu that lets the player direct Santa Claus with a limited number of actions.
 *
 * @author Adam Mankai
 */
public class Menu {

    private final List<Command> commands;
    private final ConsoleReader reader;

    /**
     * Creates a menu.
     *
     * @param commands the actions of the menu
     * @param reader   the reader used to get the choices of the player
     */
    public Menu(List<Command> commands, ConsoleReader reader) {
        // List.copyOf fait une copie : la liste ne peut plus être changée de l'extérieur.
        this.commands = List.copyOf(commands);
        this.reader = reader;
    }

    /**
     * Shows the menu again and again until the player has no action left
     * or types 0. Each command run uses one action.
     *
     * @param maxActions the number of actions allowed
     */
    public void run(int maxActions) {
        int actions = 0;
        // Le menu revient tant qu'il reste des actions.
        while (actions < maxActions) {
            System.out.println(Colors.YELLOW + "Actions restantes : " + (maxActions - actions) + Colors.RESET);
                      for (int i = 0; i < commands.size(); i++) {
                System.out.println(Colors.RED + (i + 1) + ". " + Colors.RESET + commands.get(i).getLabel());
            }
            System.out.println(Colors.RED + "0." + Colors.RESET + " Terminer le tour");
            int choice = reader.readInt("> ");
            if (choice == 0) {
                // 0 : le joueur termine son tour.
                return;
            } else if (choice >= 1 && choice <= commands.size()) {
                // Numéro valide : on lance la commande.
                commands.get(choice - 1).execute();
                actions++;
            } else {
                System.out.println("Choix invalide");
            }
        }
    }
}