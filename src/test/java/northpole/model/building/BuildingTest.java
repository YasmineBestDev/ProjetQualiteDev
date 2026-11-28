package northpole.model.building;

import northpole.model.character.Elf;
import northpole.model.character.GameCharacter;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BuildingTest {

    private static class TestBuilding extends Building {
        TestBuilding(double area, int capacity) {
            super(area, capacity);
        }

        @Override
        public void runActivities() {
        }
    }

    @Test
    void newBuildingIsEmpty() {
        Building building = new TestBuilding(50, 2);
        assertEquals(0, building.getNumberOfCharacters());
    }

    @Test
    void negativeCapacityIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new TestBuilding(50, -1));
    }

    @Test
    void welcomeAddsACharacter() {
        Building building = new TestBuilding(50, 2);
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        building.welcome(elf);
        assertEquals(1, building.getNumberOfCharacters());
        assertTrue(building.getCharacters().contains(elf));
    }

    @Test
    void welcomeRefusesTheSameCharacterTwice() {
        Building building = new TestBuilding(50, 2);
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        building.welcome(elf);
        assertThrows(IllegalStateException.class, () -> building.welcome(elf));
    }

    @Test
    void welcomeRefusesWhenBuildingIsFull() {
        Building building = new TestBuilding(50, 1);
        building.welcome(new Elf("Kubrick", 'M', 80));
        assertThrows(IllegalStateException.class,
                () -> building.welcome(new Elf("Buddy", 'M', 30)));
    }

    @Test
    void leaveRemovesTheCharacter() {
        Building building = new TestBuilding(50, 2);
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        building.welcome(elf);
        building.leave(elf);
        assertEquals(0, building.getNumberOfCharacters());
        assertFalse(building.getCharacters().contains(elf));
    }

    @Test
    void leaveRefusesACharacterWhoIsNotInside() {
        Building building = new TestBuilding(50, 2);
        GameCharacter elf = new Elf("Kubrick", 'M', 80);
        assertThrows(IllegalStateException.class, () -> building.leave(elf));
    }

    @Test
    void cleanRefusesABuildingThatIsAlreadyClean() {
        Building building = new TestBuilding(50, 2);
        assertThrows(IllegalStateException.class, building::clean);
    }
}