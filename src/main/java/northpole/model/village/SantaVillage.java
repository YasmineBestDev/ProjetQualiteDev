package northpole.model.village;

import northpole.command.*;
import northpole.model.building.*;
import northpole.model.character.*;
import northpole.model.event.FuneralEncounter;
import northpole.model.food.BasicFood;
import northpole.model.colors.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import northpole.model.colony.Colony;

/**
 * Santa's village: it holds the buildings where the characters live.
 *
 * @author Adam Mankai
 */
public class SantaVillage {

    private final List<Building> buildings;
    private final double maxArea;
    private final int maxCapacity;
    // Nombre de tours d'une partie.
    private static final int NUMBER_OF_TURNS = 10;
    private final SantaClaus santa;
    // La difficulté donne le seuil de victoire. Moyen par défaut.
    private Difficulty difficulty = Difficulty.MEDIUM;
    // En dessous de ce total de magie de Noël, la partie est perdue.
    private static final int LOSE_THRESHOLD = 700;
    // La colonie de loups-garous (elle peut être absente).
    private Colony colony;

    /**
     * Creates a village without any building.
     *
     * @param maxArea     the maximum total area of the buildings
     * @param maxCapacity the maximum total capacity of the buildings
     * @throws IllegalArgumentException if the area or the capacity is not positive
     */
    public SantaVillage(double maxArea, int maxCapacity) {
        if (maxArea <= 0 || maxCapacity <= 0) {
            throw new IllegalArgumentException("The capacity and area must be positive");
        }

        this.maxArea = maxArea;
        this.maxCapacity = maxCapacity;
        this.santa = SantaClaus.getInstance();

        buildings = new ArrayList<>();
    }

    /**
     * Adds a building to the village.
     *
     * @param building the building to add
     * @throws IllegalStateException if the village has no room left for it
     */
    public void addBuilding(Building building) {
        // On additionne la surface et la capacité de tous les bâtiments.
        double totalArea = building.getArea();
        int totalCapacity = building.getCapacity();

        for (Building other : buildings) {
            totalArea += other.getArea();
            totalCapacity += other.getCapacity();
        }

        // Le village refuse un bâtiment s'il dépasse la surface ou la capacité maximales.
        if (totalArea > maxArea || totalCapacity > maxCapacity) {
            throw new IllegalStateException("The village cannot accept this building ");
        }
        buildings.add(building);
    }

    /**
     * Returns the buildings of the village.
     *
     * @return an unmodifiable list of the buildings
     */
    public List<Building> getBuildings() {
        return Collections.unmodifiableList(buildings);
    }

    /** {@return Santa Claus} */
    public SantaClaus getSantaClaus() {
        return santa;
    }

    /** {@return the colony of werewolves, or null if there is none} */
    public Colony getColony() {
        return colony;
    }

    /**
     * Sets the colony of werewolves.
     *
     * @param colony the colony
     */
    public void setColony(Colony colony) {
        this.colony = colony;
    }

    /**
     * Lets one turn pass: the colony, then each building with its characters,
     * then the funeral encounters.
     *
     * @param random the random generator
     */
    public void passTime(Random random) {
        // La colonie vit son tour en premier.
        if (colony != null) {
            colony.passTime(random);
        }
        FuneralEncounter encounter = new FuneralEncounter();
        for (Building building : buildings) {
            building.passTime(random);

            // Chaque personnage du bâtiment vit son tour.
            for (GameCharacter character : building.getCharacters()) {
                character.passTime(random);
            }

            // Une rencontre funèbre peut avoir lieu dans le bâtiment.
            encounter.trigger(building, random);
        }
    }

    /** {@return the number of characters in all the buildings} */
    public int countCharacters() {
        int total = 0;
        for (Building building : buildings) {
            total += building.getNumberOfCharacters();
        }
        return total;
    }

    /** {@return the total Christmas magic of the village, given by the clock tower} */
    public int getTotalMagic() {
        return ClockTower.getInstance().getTotalMagic(buildings);
    }

    /**
     * Gives the state of the game: won above the win threshold of the
     * difficulty, lost under the lose threshold, otherwise in progress.
     *
     * @return the game status
     */
    public GameStatus getStatus() {
        int totalMagic = getTotalMagic();
        if (totalMagic > difficulty.getWinThreshold()) {
            return GameStatus.WON;
        }
        if (totalMagic < LOSE_THRESHOLD) {
            return GameStatus.LOST;
        }
        return GameStatus.IN_PROGRESS;
    }

    /** Prints the total magic with the win and lose thresholds. */
    public void displayMagic() {
        System.out.println(Colors.GREEN + "Magie de Noël totale : " + getTotalMagic()
                + " (victoire au-dessus de " + difficulty.getWinThreshold()
                + ", défaite en dessous de " + LOSE_THRESHOLD + ")\n" + Colors.RESET);
    }

    /** Prints the characters of each building that is not empty. */
    public void displayCharacters() {
        System.out.println(Colors.RED + "Personnages du village : " + countCharacters() + Colors.RESET);
        for (Building building : buildings) {
            if (building.getNumberOfCharacters() > 0) {
                System.out.println(Colors.GREEN + "* " + building.getClass().getSimpleName() + Colors.RESET);
                for (GameCharacter character : building.getCharacters()) {
                    System.out.println("  " + character.getSummary());
                }
            }
        }
    }

    // Crée le village de départ : les bâtiments, puis les personnages.
    private static SantaVillage createVillage() {
        SantaVillage village = new SantaVillage(10000.0, 500);

        // La réserve de nourriture, utilisée par la confiserie.
        Reserve reserve = new Reserve(40.0, 50);
        reserve.addFood(BasicFood.BISCUITS, 20);

        Cabin cabin1 = new Cabin(50.0, 10);
        Cabin cabin2 = new Cabin(30.0, 5);
        Enclosure closedEnclosure = new Enclosure(80.0, 20, false);
        Enclosure openEnclosure = new Enclosure(80.0, 20, true);
        Playground playground = new Playground(200.0, 20);
        MagicSchool school = new MagicSchool(100.0, 15);
        WorkShop workShop = new WorkShop(80.0, 10);
        PostOffice postOffice = new PostOffice(60.0, 8);
        ToyShop toyShop = new ToyShop(70.0, 10);

        // On ajoute les bâtiments au village.
        village.addBuilding(reserve);
        village.addBuilding(new CandyShop(60.0, 15, reserve));
        village.addBuilding(cabin1);
        village.addBuilding(cabin2);
        village.addBuilding(closedEnclosure);
        village.addBuilding(openEnclosure);
        village.addBuilding(playground);
        village.addBuilding(school);
        village.addBuilding(workShop);
        village.addBuilding(postOffice);
        village.addBuilding(toyShop);
        village.addBuilding(ClockTower.getInstance());
        village.addBuilding(SantaHouse.getInstance());

        // On place les personnages dans les bâtiments.
        cabin1.welcomeCharacter(new Elf("Legolas", 'M', 300));
        cabin1.welcomeCharacter(new VisitingChild("gabou", 'M', 9));
        cabin2.welcomeCharacter(new ChristmasFairy("Kubrick", 'F', 40));
        workShop.welcomeCharacter(new Elf("Buddy", 'M', 30));
        workShop.welcomeCharacter(new ChristmasFairy("Clochette", 'F', 25));
        postOffice.welcomeCharacter(new PostmanElf("Hermes", 'M', 50));
        toyShop.welcomeCharacter(new VisitingChild("Matteo", 'F', 7));

        school.welcomeCharacter(new NorthSpirit("Coppola", 'F', 200));
        playground.welcomeCharacter(new VisitingChild("Lucas", 'M', 8));
        playground.welcomeCharacter(new Werewolf("Fenrir", 'M', 40));
        playground.welcomeCharacter(new LivingSnowman("Sid", 'M', 3));
        closedEnclosure.welcomeCharacter(new Reindeer("Rudolph", 'M', 8));
        closedEnclosure.welcomeCharacter(new Reindeer("Comet", 'F', 6));

        // Les loups-garous vivent dans l'enclos ouvert, où la colonie se forme.
        openEnclosure.welcomeCharacter(new Werewolf("Robert Pattinson", 'M', 30));
        openEnclosure.welcomeCharacter(new Werewolf("Isabelle Adjani", 'F', 25, 55, 10));
        openEnclosure.welcomeCharacter(new Werewolf("Robert De Niro", 'M', 30, 65, 10));
        openEnclosure.welcomeCharacter(new Werewolf("Florence Pugh", 'F', 22, 45, 10));
        openEnclosure.welcomeCharacter(new Werewolf("Al Pacino", 'M', 28, 60, 10));
        village.setColony(new Colony(openEnclosure));

        return village;
    }

    /**
     * Sets the difficulty, which gives the win threshold.
     *
     * @param difficulty the difficulty chosen by the player
     */
    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Starts the game: asks for the difficulty, then plays the turns.
     *
     * @param args not used
     */
    public static void main(String[] args) {

        SantaVillage village = createVillage();
                ConsoleReader reader = new ConsoleReader();

        System.out.println(Colors.GREEN + "\n=========================`* " + Colors.GREEN + "BIENVENUE" + Colors.RED + Colors.GREEN + " *`=========================\n" + Colors.RESET);
        System.out.println("Vous êtes dans le village du Père Noël ! Ce village dynamique a besoin d'être entretenu par vous.\nL'objectif est d'augmenter la magie de Noël tout en gérant les événements qui surviennent, en s'occupant des personnages et en veillant à la bonne gestion du village.\nVous disposez de 10 tours. Vous remportez la victoire si votre magie de Noël dépasse le seuil de la difficulté choisie, et vous perdez si elle passe sous 700. À chaque tour, vous disposez de 3 actions.\nBonne chance !\n");
        // Le joueur choisit la difficulté.
        System.out.println("Difficulté : 1. Facile  2. Moyen  3. Difficile");
        int choice = reader.readInt("Votre choix ? ");
        village.setDifficulty(Difficulty.fromChoice(choice));
        SantaClaus santa = village.getSantaClaus();

        // Les actions du menu : une commande par action.
        ExamineBuildingCommand examine = new ExamineBuildingCommand(santa, village, reader);
        CleanBuildingCommand clean = new CleanBuildingCommand(santa, village, reader);
        TransferCharacterCommand transfer = new TransferCharacterCommand(santa, village, reader);
        ViewColonyCommand viewColony = new ViewColonyCommand(village);
        Menu menu = new Menu(List.of(examine, clean, transfer, viewColony), reader);

        Random random = new Random();

        // On joue au plus NUMBER_OF_TURNS tours, et on s'arrête dès la victoire ou la défaite.
        GameStatus status = GameStatus.IN_PROGRESS;
        for (int i = 0; i < NUMBER_OF_TURNS && status == GameStatus.IN_PROGRESS; i++) {
         
            System.out.println(Colors.RED + "### TOUR " + (i + 1) + " SUR " + NUMBER_OF_TURNS + " ###\n" + Colors.RESET);
            // La tour de l'horloge donne l'heure.
          
            System.out.println("Heure : " + ClockTower.getInstance().getTime());
            // Le temps passe, puis on affiche le village et la colonie.
            village.passTime(random);
            village.displayCharacters();
            System.out.println(Colors.RED + "\n### COLONIE DE LYCANTHROPES ###\n" + Colors.RESET);
            viewColony.execute();
            village.displayMagic();
            // Le joueur a 3 actions par tour.
            menu.run(3);
            status = village.getStatus();
        }

        if (status == GameStatus.WON) {
            System.out.println("Victoire ! La magie de Noël est assez élevée : le Père Noël lance la tournée !");
        } else if (status == GameStatus.LOST) {
            System.out.println("Défaite... la magie de Noël est trop faible, la tournée est annulée.");
        } else {
            System.out.println("Fin des " + NUMBER_OF_TURNS + " tours : la magie n'a pas suffi pour lancer la tournée.");
        }
    }
}