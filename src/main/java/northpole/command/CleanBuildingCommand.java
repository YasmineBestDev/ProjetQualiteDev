package northpole.command;

import northpole.model.building.Building;
import northpole.model.exceptions.BuildingAlreadyCleanException;
import northpole.model.exceptions.BuildingIsOccupiedException;
import northpole.model.village.SantaClaus;
import northpole.model.village.SantaVillage;


/**
 * Command menu that ask for the maintenance of a building.
 *
 * @author Adam Mankai
 */

public class CleanBuildingCommand implements Command {


    private final SantaClaus santa;
    private final SantaVillage village;
    private final ConsoleReader reader;

    public CleanBuildingCommand(SantaClaus santa, SantaVillage village, ConsoleReader reader) {
        this.santa = santa;
        this.village = village;
        this.reader = reader;
    }

    @Override
    public void execute() {
        Building building = reader.chooseBuilding(village, "Quel bâtiment ? ");
        if (building == null) {
            return;
        }
        try {
            santa.requestCleaning(building);
            System.out.println("Bâtiment entretenu.");
        } catch (BuildingIsOccupiedException | BuildingAlreadyCleanException e) {
            System.out.println("Impossible : " + e.getMessage());
        }
    }

    @Override
    public String getLabel() {
        return "Entretenir un batiment";
    }
}
