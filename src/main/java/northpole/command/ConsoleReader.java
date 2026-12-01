package northpole.command;

import northpole.model.building.Building;
import northpole.model.village.SantaVillage;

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
        List<Building> buildingList = village.getBuildings();
        for (int i = 0; i < village.getBuildings().size(); i++) {
            System.out.println((i + 1) + ". " + buildingList.get(i).getClass().getSimpleName());
        }
        int index = readInt(prompt) - 1;
        if (index < 0 || index >= buildingList.size()) {
            System.out.println("Choix invalide");
            return null;
        }

        return buildingList.get(index);
    }

}
