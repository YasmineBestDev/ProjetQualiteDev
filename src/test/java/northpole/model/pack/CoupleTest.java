package northpole.model.pack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import northpole.model.character.Age;
import northpole.model.character.Sex;
import northpole.model.character.Werewolf;
import org.junit.jupiter.api.Test;

class CoupleTest {

    private static Werewolf wolf(String name, char gender, int strength) {
        return new Werewolf(name, gender, 5, strength, 10);
    }

    @Test
    void aCoupleKeepsItsMaleAndItsFemale() {
        Werewolf male = wolf("Alpha", 'M', 90);
        Werewolf female = wolf("Alphine", 'F', 80);
        Couple couple = new Couple(male, female);
        assertSame(male, couple.getMale());
        assertSame(female, couple.getFemale());
    }

    @Test
    void aCoupleRefusesANullWolf() {
        Werewolf male = wolf("Alpha", 'M', 90);
        Werewolf female = wolf("Alphine", 'F', 80);
        assertThrows(IllegalArgumentException.class, () -> new Couple(null, female));
        assertThrows(IllegalArgumentException.class, () -> new Couple(male, null));
    }

    @Test
    void aCoupleNeedsOneMaleAndOneFemale() {
        Werewolf male = wolf("Alpha", 'M', 90);
        Werewolf female = wolf("Alphine", 'F', 80);
        assertThrows(IllegalArgumentException.class, () -> new Couple(male, wolf("Other", 'M', 70)));
        assertThrows(IllegalArgumentException.class, () -> new Couple(female, male));
    }

    @Test
    void includesRecognizesTheTwoPartnersOnly() {
        Werewolf male = wolf("Alpha", 'M', 90);
        Werewolf female = wolf("Alphine", 'F', 80);
        Couple couple = new Couple(male, female);
        assertTrue(couple.includes(male));
        assertTrue(couple.includes(female));
        assertFalse(couple.includes(wolf("Other", 'M', 70)));
    }

    @Test
    void theSummaryNamesTheTwoPartners() {
        Couple couple = new Couple(wolf("Alpha", 'M', 90), wolf("Alphine", 'F', 80));
        assertTrue(couple.getSummary().contains("Alpha"));
        assertTrue(couple.getSummary().contains("Alphine"));
    }

    @Test
    void aLitterHasBetweenOneAndSevenBabies() {
        Couple couple = new Couple(wolf("Alpha", 'M', 90), wolf("Alphine", 'F', 80));
        for (int seed = 0; seed < 50; seed++) {
            int size = couple.haveBabies(new Random(seed)).size();
            assertTrue(size >= Couple.MIN_BABIES && size <= Couple.MAX_BABIES);
        }
    }

    @Test
    void everyLitterSizeFromOneToSevenCanHappen() {
        Couple couple = new Couple(wolf("Alpha", 'M', 90), wolf("Alphine", 'F', 80));
        Set<Integer> sizes = new HashSet<>();
        for (int seed = 0; seed < 400; seed++) {
            sizes.add(couple.haveBabies(new Random(seed)).size());
        }
        assertEquals(Set.of(1, 2, 3, 4, 5, 6, 7), sizes);
    }

    @Test
    void babiesAreLoneYoungWolvesWithAStrengthBetweenTenAndThirty() {
        Couple couple = new Couple(wolf("Alpha", 'M', 90), wolf("Alphine", 'F', 80));
        for (int seed = 0; seed < 30; seed++) {
            for (Werewolf baby : couple.haveBabies(new Random(seed))) {
                assertTrue(baby.isLone());
                assertEquals(Age.fromAge(1), baby.getAgeCategory());
                assertTrue(baby.getStrength() >= 10 && baby.getStrength() <= 30);
            }
        }
    }

    @Test
    void everyBabyHasAUniqueName() {
        Couple couple = new Couple(wolf("Alpha", 'M', 90), wolf("Alphine", 'F', 80));
        Set<String> names = new HashSet<>();
        int total = 0;
        for (int seed = 0; seed < 30; seed++) {
            List<Werewolf> litter = couple.haveBabies(new Random(seed));
            total += litter.size();
            for (Werewolf baby : litter) {
                names.add(baby.getName());
            }
        }
        assertEquals(total, names.size());
    }

    @Test
    void bothSexesAreBorn() {
        Couple couple = new Couple(wolf("Alpha", 'M', 90), wolf("Alphine", 'F', 80));
        Set<Sex> sexes = new HashSet<>();
        for (int seed = 0; seed < 30; seed++) {
            for (Werewolf baby : couple.haveBabies(new Random(seed))) {
                sexes.add(baby.getSex());
            }
        }
        assertEquals(Set.of(Sex.MALE, Sex.FEMALE), sexes);
    }
}
