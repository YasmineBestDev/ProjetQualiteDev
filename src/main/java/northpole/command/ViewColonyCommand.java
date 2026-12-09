package northpole.command;

import northpole.model.colony.Colony;
import northpole.model.village.SantaVillage;

/**
 * Commande of the menu which display the state of the colony of the lycanthropes.
 *
 * @author Adam Mankai
 */
public class ViewColonyCommand implements Command {

    private final SantaVillage village;

    public ViewColonyCommand(SantaVillage village) {
        this.village = village;
    }

    @Override
    public void execute() {
        Colony colony = village.getColony();

        // Si le village n'a pas de colonie, on prévient le joueur
        if (colony == null) {
            System.out.println("Il n'y a pas de colonie de lycanthropes dans ce village.");
            return;
        }

        String summary = colony.getSummary();

        // Si la colonie est vide, il n'y a rien à afficher
        if (summary.isEmpty()) {
            System.out.println("La colonie est vide pour l'instant.");
            return;
        }

        System.out.println(summary);
    }

    @Override
    public String getLabel() {
        return "Voir la colonie de lycanthropes";
    }
}