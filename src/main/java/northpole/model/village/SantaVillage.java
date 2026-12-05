package northpole.model.village;

import northpole.command.*;
import northpole.model.building.Building;
import northpole.model.building.Cabin;
import northpole.model.character.Elf;
import northpole.model.character.GameCharacter;
import northpole.model.character.Reindeer;
import northpole.model.character.VisitingChild;
import northpole.model.event.FuneralEncounter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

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

    public void passTime(Random random) {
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

    public void displayCharacters() {
        System.out.println("Personnages du village : " + countCharacters());
        for (Building building : buildings) {
            System.out.println(building.getClass().getSimpleName());
            for (GameCharacter character : building.getCharacters()) {
                System.out.println("  " + character);
            }
        }
    }



    public static void main(String[] args) {

        SantaVillage village = new SantaVillage(10000.0, 500);

        Cabin cabin1 = new Cabin(50.0, 10);
        Cabin cabin2 = new Cabin(30.0, 5);

        village.addBuilding(cabin1);
        village.addBuilding(cabin2);

        cabin1.welcomeCharacter(new Elf("Legolas", 'M', 300));
        cabin2.welcomeCharacter(new VisitingChild("gabou", 'M', 9));

        ConsoleReader reader = new ConsoleReader();
        SantaClaus santa = village.getSantaClaus();

        ExamineBuildingCommand examine = new ExamineBuildingCommand(santa, village, reader);
        CleanBuildingCommand clean = new CleanBuildingCommand(santa, village, reader);
        TransferCharacterCommand transfer = new TransferCharacterCommand(santa, village, reader);

        Menu menu = new Menu(List.of(examine, clean, transfer), reader);

        Random random = new Random();
        for (int i = 0; i < NUMBER_OF_TURNS; i++) {
            System.out.println("--- Tour " + (i + 1) + " sur " + NUMBER_OF_TURNS + " ---");
            village.passTime(random);
            village.displayCharacters();
            menu.run(3);
        }
    }
}