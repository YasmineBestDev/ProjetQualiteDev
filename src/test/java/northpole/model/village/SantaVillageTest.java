package northpole.model.village;

import northpole.model.building.Building;
import northpole.model.building.Cabin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SantaVillageTest {

    private SantaVillage village;
    private Building building;

    /**Each test start with a new village */
    @BeforeEach
    void setUp() {
        village = new SantaVillage();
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
}