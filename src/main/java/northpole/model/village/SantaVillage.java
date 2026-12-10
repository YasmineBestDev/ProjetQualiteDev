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
    private static final int NUMBER_OF_TURNS = 10;
    private final SantaClaus santa;
    private static final int WIN_THRESHOLD = 1500;
    private static final int LOSE_THRESHOLD = 500;
    private Colony colony;

    /**
     * Creates a village without any building.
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
     */
    public void addBuilding(Building building) {
        double totalArea = building.getArea();
        int totalCapacity = building.getCapacity();

        for (Building other : buildings) {
            totalArea += other.getArea();
            totalCapacity += other.getCapacity();

        }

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

    public SantaClaus getSantaClaus() {
        return santa;
    }

    public Colony getColony() {
        return colony;
    }

    public void setColony(Colony colony) {
        this.colony = colony;
    }

    public void passTime(Random random) {
        if (colony != null) {
            colony.passTime(random);
        }
        FuneralEncounter encounter = new FuneralEncounter();
        for (Building building : buildings) {
            building.passTime(random);

            for (GameCharacter character : building.getCharacters()) {
                character.passTime(random);
            }

            encounter.trigger(building, random);
        }

    }

    public int countCharacters() {
        int total = 0;
        for (Building building : buildings) {
            total += building.getNumberOfCharacters();
        }
        return total;
    }

    public int getTotalMagic() {
        return ClockTower.getInstance().getTotalMagic(buildings);
    }

    public GameStatus getStatus() {
        int totalMagic = getTotalMagic();
        if (totalMagic > WIN_THRESHOLD) {
            return GameStatus.WON;
        }
        if (totalMagic < LOSE_THRESHOLD) {
            return GameStatus.LOST;
        }
        return GameStatus.IN_PROGRESS;
    }

    public void displayMagic() {
        System.out.println(Colors.GREEN + "Magie de Noël totale : " + getTotalMagic()
                + " (victoire au-dessus de " + WIN_THRESHOLD
                + ", défaite en dessous de " + LOSE_THRESHOLD + ")\n" + Colors.RESET);
    }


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

    private static SantaVillage createVillage() {
        SantaVillage village = new SantaVillage(10000.0, 500);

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
        openEnclosure.welcomeCharacter(new Werewolf("Robert Pattinson", 'M', 30));
        openEnclosure.welcomeCharacter(new Werewolf("Isabelle Adjani", 'F', 25, 55, 10));
        openEnclosure.welcomeCharacter(new Werewolf("Robert De Niro", 'M', 30, 65, 10));
        openEnclosure.welcomeCharacter(new Werewolf("Florence Pugh", 'F', 22, 45, 10));
        openEnclosure.welcomeCharacter(new Werewolf("Al pacino", 'M', 28, 60, 10));
        village.setColony(new Colony(openEnclosure));

        return village;

    }

    public static void main(String[] args) {

        SantaVillage village = createVillage();
        ConsoleReader reader = new ConsoleReader();
        SantaClaus santa = village.getSantaClaus();

        ExamineBuildingCommand examine = new ExamineBuildingCommand(santa, village, reader);
        CleanBuildingCommand clean = new CleanBuildingCommand(santa, village, reader);
        TransferCharacterCommand transfer = new TransferCharacterCommand(santa, village, reader);
        ViewColonyCommand viewColony = new ViewColonyCommand(village);
        Menu menu = new Menu(List.of(examine, clean, transfer, viewColony), reader);

        Random random = new Random();

        GameStatus status = GameStatus.IN_PROGRESS;
        for (int i = 0; i < NUMBER_OF_TURNS && status == GameStatus.IN_PROGRESS; i++) {
            System.out.println(Colors.GREEN + "\n=========================`* " + Colors.GREEN + "BIENVENUE" + Colors.RED + Colors.GREEN + " *`=========================\n" + Colors.RESET);
            System.out.println("Vous êtes dans le village du Père Noël ! Ce village dynamique a besoin d'être entretenu par vous.\nL'objectif est d'augmenter la magie de Noël tout en gérant les événements qui surviennent, en s'occupant des personnages et en veillant à la bonne gestion du village.\nVous disposez de 10 tours. Vous remportez la victoire si votre magie de Noël est supérieure à 1500, et vous perdez si elle est inférieure à 500. Pour chaque tour, vous disposez de 3 actions à chaque tour.\nBonne chance !\n");
            System.out.println(Colors.RED + "### TOUR " + (i + 1) + " SUR " + NUMBER_OF_TURNS + " ###\n" + Colors.RESET);
            village.passTime(random);
            village.displayCharacters();
            System.out.println(Colors.RED + "\n### COLONIE DE LYCANTHROPES ###\n" + Colors.RESET);
            viewColony.execute();
            village.displayMagic();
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