package northpole.model.event;

import northpole.model.character.Elf;
import northpole.model.character.Reindeer;
import northpole.model.character.Werewolf;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests of the funeral encounters.
 *
 * @author Adam Mankai
 */
class FuneralEncounterTest {

    @Test
    void calmHumanoidHasBaseChance() {
        FuneralEncounter encounter = new FuneralEncounter();
        Elf elf = new Elf("Legolas", 'M', 300);
        Reindeer reindeer = new Reindeer("Rudolph", 'M', 8);
        assertEquals(0.05, encounter.computeDevourChance(elf, reindeer), 0.0001);
    }

    @Test
    void noisyHumanoidHasNoisyChance() {
        FuneralEncounter encounter = new FuneralEncounter();
        Elf elf = new Elf("Legolas", 'M', 300);
        Reindeer reindeer = new Reindeer("Rudolph", 'M', 8);
        elf.setIsNoisy(true);
        assertEquals(0.2, encounter.computeDevourChance(elf, reindeer), 0.0001);
    }

    @Test
    void restingHumanoidHasRestingChance() {
        FuneralEncounter encounter = new FuneralEncounter();
        Elf elf = new Elf("Legolas", 'M', 300);
        Reindeer reindeer = new Reindeer("Rudolph", 'M', 8);
        elf.rest();
        assertEquals(0.4, encounter.computeDevourChance(elf, reindeer), 0.0001);
    }

    @Test
    void restingHasPriorityOverNoisy() {
        FuneralEncounter encounter = new FuneralEncounter();
        Elf elf = new Elf("Legolas", 'M', 300);
        Reindeer reindeer = new Reindeer("Rudolph", 'M', 8);
        elf.rest();
        elf.setIsNoisy(true);
        assertEquals(0.4, encounter.computeDevourChance(elf, reindeer), 0.0001);
    }

    @Test
    void werewolfMultipliesTheChance() {
        FuneralEncounter encounter = new FuneralEncounter();
        Elf elf = new Elf("Legolas", 'M', 300);
        Werewolf werewolf = new Werewolf("Robert Pattinson", 'M', 30);
        elf.rest();
        assertEquals(0.8, encounter.computeDevourChance(elf, werewolf), 0.0001);
    }
}