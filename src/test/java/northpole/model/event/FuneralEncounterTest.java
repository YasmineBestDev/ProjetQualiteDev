package northpole.model.event;

import northpole.model.building.Playground;
import northpole.model.character.Elf;
import northpole.model.character.Reindeer;
import northpole.model.character.Werewolf;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the funeral encounters.
 *
 * @author Adam Mankai
 */
class FuneralEncounterTest {

    private static Random fixedRandom(double value) {
        return new Random() {
            @Override
            public double nextDouble() {
                return value;
            }

            @Override
            public int nextInt(int bound) {
                return 0;
            }
        };
    }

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

    @Test
    void triggerDevoursTheHumanoidWhenTheDrawIsLow() {
        FuneralEncounter encounter = new FuneralEncounter();
        Playground playground = new Playground(100, 5);
        Elf elf = new Elf("Legolas", 'M', 300);
        Werewolf werewolf = new Werewolf("Robert Pattinson", 'M', 30);
        playground.welcomeCharacter(elf);
        playground.welcomeCharacter(werewolf);

        encounter.trigger(playground, fixedRandom(0.0));

        assertFalse(playground.getCharacters().contains(elf));
    }

    @Test
    void triggerDoesNothingWhenTheDrawIsHigh() {
        FuneralEncounter encounter = new FuneralEncounter();
        Playground playground = new Playground(100, 5);
        Elf elf = new Elf("Legolas", 'M', 300);
        Werewolf werewolf = new Werewolf("Robert Pattinson", 'M', 30);
        playground.welcomeCharacter(elf);
        playground.welcomeCharacter(werewolf);

        encounter.trigger(playground, fixedRandom(0.99));

        assertTrue(playground.getCharacters().contains(elf));
        assertEquals(50, elf.getChristmasMagicMetric());
    }

    @Test
    void triggerDoesNothingWithoutCreature() {
        FuneralEncounter encounter = new FuneralEncounter();
        Playground playground = new Playground(100, 5);
        Elf elf = new Elf("Legolas", 'M', 300);
        playground.welcomeCharacter(elf);

        encounter.trigger(playground, fixedRandom(0.0));

        assertTrue(playground.getCharacters().contains(elf));
    }

    @Test
    void triggerDevoursOnlyTheRestingHumanoidWhenTheDrawIsInTheMiddle() {
        FuneralEncounter encounter = new FuneralEncounter();
        Playground playground = new Playground(100, 5);
        Elf calmElf = new Elf("Legolas", 'M', 300);
        Elf restingElf = new Elf("Buddy", 'M', 30);
        Werewolf werewolf = new Werewolf("Robert Pattinson", 'M', 30);
        restingElf.rest();
        playground.welcomeCharacter(calmElf);
        playground.welcomeCharacter(restingElf);
        playground.welcomeCharacter(werewolf);

        encounter.trigger(playground, fixedRandom(0.3));

        assertTrue(playground.getCharacters().contains(calmElf));
        assertFalse(playground.getCharacters().contains(restingElf));
    }

    @Test
    void triggerLowersTheMagicOfTheWitnesses() {
        FuneralEncounter encounter = new FuneralEncounter();
        Playground playground = new Playground(100, 5);
        Elf calmElf = new Elf("Legolas", 'M', 300);
        Elf restingElf = new Elf("Buddy", 'M', 30);
        Werewolf werewolf = new Werewolf("Robert Pattinson", 'M', 30);
        restingElf.rest();
        playground.welcomeCharacter(calmElf);
        playground.welcomeCharacter(restingElf);
        playground.welcomeCharacter(werewolf);

        encounter.trigger(playground, fixedRandom(0.3));

        assertEquals(20, calmElf.getChristmasMagicMetric());
    }
}