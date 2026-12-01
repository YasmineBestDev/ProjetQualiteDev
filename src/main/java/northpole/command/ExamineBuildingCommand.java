package northpole.command;

import northpole.model.building.Building;
import northpole.model.village.SantaClaus;
import northpole.model.village.SantaVillage;

/**
 * Menu command that let Santa Claus examine a building.
 *
 * @author Adam Mankai
 */

public class ExamineBuildingCommand implements Command {


    private final SantaClaus santa;
    private final SantaVillage village;
    private final ConsoleReader reader;

    public ExamineBuildingCommand(SantaClaus santa, SantaVillage village, ConsoleReader reader) {
        this.santa = santa;
        this.village = village;
        this.reader = reader;
    }

    @Override
    public void execute() {
        Building building = reader.chooseBuilding(village, "Quel batiment ? ");
        if (building == null) {
            return;
        }
        santa.examine(building);
    }

    @Override
    public String getLabel() {
        return "Examiner un batiment";
    }
}
