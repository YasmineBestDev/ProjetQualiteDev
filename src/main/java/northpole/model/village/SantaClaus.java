package northpole.model.village;

import northpole.model.building.Building;
import northpole.model.character.GameCharacter;
import northpole.model.character.Werewolf;
import northpole.model.exceptions.BuildingIsOccupiedException;
import northpole.model.exceptions.CharacterNotAllowedException;
import northpole.model.exceptions.CharacterNotFoundException;

/**
 * Santa Claus of the village: only one instance exists (Singleton).
 *
 * @author Adam Mankai
 */

public class SantaClaus {

    private static SantaClaus santa;

    private SantaClaus() {

    }

    /**
     * Returns the only Santa Claus, creating it on the first call.
     *
     * @return the unique Santa Claus
     */

    public static SantaClaus getInstance() {
        if (santa == null) {
            santa = new SantaClaus();
        }
        return santa;
    }

    /**
     * Displays the caracteristics of a building and their characters.
     *
     * @param building the building to examine
     */

    public void examine(Building building) {
        System.out.println(building.getClass().getSimpleName());
        System.out.println("  Superficie : " + building.getArea());
        System.out.println("  Capacité : " + building.getCapacity());
        System.out.println("  Propreté : " + building.getCleanliness());
        String details = building.getDetails();
        if (!details.isEmpty()) {
            System.out.println(details);
        }
        System.out.println("  Personnages (" + building.getNumberOfCharacters() + ") :");
        for (GameCharacter character : building.getCharacters()) {
            System.out.println("    " + character.getSummary());
        }
    }
    /**
     * Asks for the maintenance of a building.
     *
     * @param building the building to clean
     * @throws BuildingIsOccupiedException if the building is occupied
     */


    public void requestCleaning(Building building) {
        building.clean();
    }


    /**
     * Transfers a character from one building to another.
     *
     * @param gameCharacter the character to move
     * @param from the building the character leaves
     * @param to the building the character enters
     * @throws CharacterNotFoundException if the character is not in the source building
     */

    public void transfer(GameCharacter gameCharacter, Building from, Building to) {
        if (!from.getCharacters().contains(gameCharacter)) {
            throw new CharacterNotFoundException("The characters you're asking for is not here or doesn't exist");
        }

        // Un lycanthrope qui vit en meute ne peut pas être déplacé tout seul
        if (gameCharacter instanceof Werewolf werewolf) {
            if (!werewolf.isLone()) {
                throw new CharacterNotAllowedException("Un lycanthrope de meute ne peut pas être déplacé seul.");
            }
        }
        to.welcomeCharacter(gameCharacter);
        from.removeCharacter(gameCharacter);
    }


}
