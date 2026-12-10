package northpole.command;

import northpole.model.building.Building;
import northpole.model.village.SantaVillage;
import northpole.model.colors.Colors;

import java.util.List;
import java.util.Scanner;

/**
 * Reads the choices of the player from the keyboard.
 *
 * @author Adam Mankai
 */
public class ConsoleReader {

    // Lit ce que le joueur tape au clavier.
    private final Scanner scanner = new Scanner(System.in);

    /** Creates a reader that uses the keyboard. */
    public ConsoleReader() {
    }

    /**
     * Asks for a number and reads it.
     *
     * @param prompt the text shown to the player
     * @return the number typed, or -1 if it is not a number
     */
    public int readInt(String prompt) {
        System.out.print(prompt);
        try {
            // parseInt change le texte en nombre : "2" devient 2.
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Lets the player choose one of the buildings of the village.
     *
     * @param village the village
     * @param prompt  the text shown to the player
     * @return the building chosen, or null if the choice is not valid
     */
    public Building chooseBuilding(SantaVillage village, String prompt) {
        return chooseBuilding(village.getBuildings(), prompt);
    }

    /**
     * Shows the buildings of a list, numbered from 1, and lets the player choose one.
     *
     * @param buildings the buildings to choose from
     * @param prompt    the text shown to the player
     * @return the building chosen, or null if the choice is not valid
     */
    public Building chooseBuilding(List<Building> buildings, String prompt) {
        // Les numéros affichés commencent à 1.
        for (int i = 0; i < buildings.size(); i++) {
            System.out.println(Colors.RED + (i + 1) + ". " + Colors.RESET + buildings.get(i).getClass().getSimpleName());
        }
        // On enlève 1, car la liste commence à 0.
        int index = readInt(prompt) - 1;
        // Numéro hors de la liste : choix refusé.
        if (index < 0 || index >= buildings.size()) {
            System.out.println("Choix invalide");
            return null;
        }

        return buildings.get(index);
    }

}