package northpole.command;

import northpole.model.building.Building;
import northpole.model.character.GameCharacter;
import northpole.model.exceptions.*;
import northpole.model.village.SantaClaus;
import northpole.model.village.SantaVillage;
import java.util.ArrayList;

import java.util.List;


/**
 * Menu command that moves a character from one building to another.
 *
 * @author Adam Mankai
 */

public class TransferCharacterCommand implements Command {


    private final SantaClaus santa;
    private final SantaVillage village;
    private final ConsoleReader reader;

    public TransferCharacterCommand(SantaClaus santa, SantaVillage village, ConsoleReader reader) {
        this.santa = santa;
        this.village = village;
        this.reader = reader;
    }

    @Override
    public void execute() {
        Building from = reader.chooseBuilding(village, "Batiment de départ ? ");
        if (from == null || from.getCharacters().isEmpty()) {
            System.out.println("Rien à transférer.");
            return;
        }
        List<GameCharacter> gameCharacterList= from.getCharacters();
        for (int i = 0; i < gameCharacterList.size(); i++) {
            System.out.println((i + 1) + ". " + gameCharacterList.get(i).getSummary());
        }
        int index = reader.readInt("Sélectionnez le personnage.") - 1;
        if (index < 0 || index >= gameCharacterList.size()) {
            System.out.println("Choix invalide");
            return;
        }
        GameCharacter character = gameCharacterList.get(index);

        List<Building> destinations = new ArrayList<>();
        for (Building building : village.getBuildings()) {
            if (building.canWelcome(character)) {
                destinations.add(building);
            }
        }
        if (destinations.isEmpty()) {
            System.out.println("Ce personnage ne peut aller dans aucun bâtiment.");
            return;
        }

        Building to = reader.chooseBuilding(destinations, "Bâtiment d'arrivée ? ");
        if (to == null) {
            return;
        }
        try {
            santa.transfer(character, from, to);
            System.out.println("Personnage transféré.");
        } catch (CharacterNotFoundException | CharacterNotAllowedException
                 | BuildingIsFullException | CharacterAlreadyExistsException e) {
            System.out.println("Action impossible : " + e.getMessage());
        }
    }

    @Override
    public String getLabel() {
        return "Transférer un personnage ! ";
    }
}
