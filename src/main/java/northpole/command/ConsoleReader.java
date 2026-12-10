package northpole.command;

import northpole.model.building.Building;
import northpole.model.village.SantaVillage;
import northpole.model.colors.Colors;

import java.util.List;
import java.util.Scanner;

/**
 * Reads the player choices from the keyboard.
 *
 * @author Adam Mankai
 */

public class ConsoleReader {

    private final Scanner scanner = new Scanner(System.in);

    public int readInt(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());

        }
        catch (NumberFormatException e) {
            return -1;
        }
    }

    public Building chooseBuilding(SantaVillage village, String prompt) {
        return chooseBuilding(village.getBuildings(), prompt);
    }

    public Building chooseBuilding(List<Building> buildings, String prompt) {
        for (int i = 0; i < buildings.size(); i++) {
            System.out.println(Colors.RED + (i + 1) + ". " + Colors.RESET + buildings.get(i).getClass().getSimpleName());
        }
        int index = readInt(prompt) - 1;
        if (index < 0 || index >= buildings.size()) {
            System.out.println("Choix invalide");
            return null;
        }

        return buildings.get(index);
    }

}
