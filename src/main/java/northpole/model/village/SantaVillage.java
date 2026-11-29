package northpole.model.village;

import northpole.model.building.Building;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Santa's village: it holds the buildings where the characters live.
 *
 * @author Adam Mankai
 */
public class SantaVillage {

    private final List<Building> buildings;

    /**
     * Creates a village without any building.
     */
    public SantaVillage() {
        buildings = new ArrayList<>();
    }

    /**
     * Adds a building to the village.
     *
     * @param building the building to add
     */
    public void addBuilding(Building building) {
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
}