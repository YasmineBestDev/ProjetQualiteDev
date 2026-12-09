package northpole.model.village;

import northpole.model.building.Building;
import northpole.model.building.Cabin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link SantaVillage}.
 *
 * @author Adam Mankai
 */

class SantaVillageTest {

    private SantaVillage village;
    private Building building;

    /**Each test start with a new village */
    @BeforeEach
    void setUp() {
        village = new SantaVillage(1000.0, 100);
        building = new Cabin(50.0, 10);
    }

    @Test
    void newVillageHasNoBuilding() {
        assertTrue(village.getBuildings().isEmpty());
    }

    @Test
    void addBuildingAddsItToTheVillage() {
        village.addBuilding(building);

        assertEquals(1, village.getBuildings().size());
    }

    @Test
    void getBuildingsIsUnmodifiable() {
        assertThrows(UnsupportedOperationException.class,
                () -> village.getBuildings().add(building));
    }

    @Test
    void addBuildingThrowsIfAreaIsTooLarge() {
        SantaVillage smallVillage = new SantaVillage(40.0, 100);

        assertThrows(IllegalStateException.class,
                () -> smallVillage.addBuilding(building));
    }

    @Test
    void addBuildingThrowsIfCapacityIsTooLarge() {
        SantaVillage smallVillage = new SantaVillage(1000.0, 5);

        assertThrows(IllegalStateException.class,
                () -> smallVillage.addBuilding(building));
    }

    @Test
    void constructorThrowsIfMaxAreaIsNotPositive() {
        assertThrows(IllegalArgumentException.class,
                () -> new SantaVillage(0.0, 100));
    }
}