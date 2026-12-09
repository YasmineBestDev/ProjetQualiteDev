package northpole.model.colony;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;
import northpole.model.building.Enclosure;
import northpole.model.character.Age;
import northpole.model.character.Werewolf;
import northpole.model.pack.Pack;
import org.junit.jupiter.api.Test;

class ColonyTest {

    // Très impétueux : un loup peut s'attaquer à n'importe quelle cible
    private static final int IMPULSIVENESS = 10_000;

    /**
     * A random generator that always answers the same thing: nextDouble() gives the
     * given value, and nextInt(bound) gives the given integers one after the other,
     * then 0. With 0.99, no random event happens; with 0.0, every one happens.
     */
    @SuppressWarnings("serial")
    private static final class FixedRandom extends Random {
        private final double value;
        private final Deque<Integer> ints = new ArrayDeque<>();

        FixedRandom(double value, Integer... ints) {
            this.value = value;
            this.ints.addAll(List.of(ints));
        }

        @Override
        public double nextDouble() {
            return value;
        }

        @Override
        public int nextInt(int bound) {
            Integer next = ints.poll();
            return (next == null) ? 0 : next;
        }

        @Override
        public boolean nextBoolean() {
            return false;
        }
    }

    private static Random quiet() {
        return new FixedRandom(0.99);
    }

    /** Smallest age that belongs to the given category, whatever the thresholds of Age are. */
    private static int ageOf(Age category) {
        for (int age = 1; age <= 200; age++) {
            if (Age.fromAge(age) == category) {
                return age;
            }
        }
        throw new IllegalStateException("No age for " + category);
    }

    private static Werewolf wolf(String name, char gender, Age category, int strength) {
        return new Werewolf(name, gender, ageOf(category), strength, IMPULSIVENESS);
    }

    /** TO ADAPT: the constructor of Enclosure (area, capacity, open). */
    private static Enclosure enclosure(int capacity) {
        return new Enclosure(1_000, capacity, false);
    }

    private static void welcome(Enclosure enclosure, Werewolf... wolves) {
        for (Werewolf w : wolves) {
            enclosure.welcomeCharacter(w);
        }
    }

    /** Makes the wolf lose several dominations against a much stronger lone wolf. */
    private static void loseDominations(Werewolf w, int times) {
        Werewolf titan = wolf("Titan", 'M', Age.ADULT, 9_000);
        for (int i = 0; i < times; i++) {
            assertFalse(w.dominate(titan));
        }
    }

    /**
     * A colony with one pack of three adults of the same strength: the alpha male,
     * a challenger (ranked β, so he has a lower level) and the alpha female.
     */
    private static final class Setup {
        final Enclosure enclosure = enclosure(100);
        final Colony colony = new Colony(enclosure);
        final Werewolf alphaMale = wolf("Alpha", 'M', Age.ADULT, 100);
        final Werewolf challenger = wolf("Challenger", 'M', Age.ADULT, 100);
        final Werewolf alphaFemale = wolf("Alphine", 'F', Age.ADULT, 100);
        final Pack pack = new Pack("l'enclos");

        Setup() {
            welcome(enclosure, alphaMale, challenger, alphaFemale);
            pack.buildHierarchy(new ArrayList<>(List.of(alphaMale, challenger, alphaFemale)));
            colony.addPack(pack);
        }

        Random challengeOfAlphaMale(double value) {
            List<Werewolf> members = new ArrayList<>(pack.getMembers());
            return new FixedRandom(value, members.indexOf(challenger), members.indexOf(alphaMale));
        }
    }

    // ---------- packs et loups ----------

    @Test
    void aNewColonyIsEmpty() {
        Colony colony = new Colony(enclosure(10));
        assertTrue(colony.getPacks().isEmpty());
        assertTrue(colony.getWerewolves().isEmpty());
        assertTrue(colony.getSolitaries().isEmpty());
    }

    @Test
    void addPackRefusesNullAndIgnoresDuplicates() {
        Colony colony = new Colony(enclosure(10));
        Pack pack = new Pack("l'enclos");
        colony.addPack(pack);
        colony.addPack(pack);
        assertEquals(1, colony.getPacks().size());
        assertThrows(IllegalArgumentException.class, () -> colony.addPack(null));
    }

    @Test
    void aColonyCanBeIteratedOverItsPacks() {
        Colony colony = new Colony(enclosure(10));
        colony.addPack(new Pack("a"));
        colony.addPack(new Pack("b"));
        int count = 0;
        for (Pack pack : colony) {
            assertNotNull(pack);
            count++;
        }
        assertEquals(2, count);
    }

    @Test
    void werewolvesAreTheOnesOfTheEnclosureAndSolitariesHaveNoPack() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf inPack = wolf("InPack", 'M', Age.ADULT, 50);
        Werewolf lone = wolf("Lone", 'F', Age.ADULT, 50);
        welcome(enclosure, inPack, lone);
        new Pack("l'enclos").addMember(inPack);
        assertEquals(2, colony.getWerewolves().size());
        assertEquals(List.of(lone), colony.getSolitaries());
    }

    // ---------- saison des amours ----------

    @Test
    void theBreedingSeasonLastsTheFirstTurnsOfEachYear() {
        Colony colony = new Colony(enclosure(10));
        assertTrue(colony.isBreedingSeason());
        for (int turn = 0; turn < Colony.SEASON_LENGTH; turn++) {
            colony.passTime(quiet());
        }
        assertFalse(colony.isBreedingSeason());
        for (int turn = Colony.SEASON_LENGTH; turn < Colony.YEAR_LENGTH; turn++) {
            colony.passTime(quiet());
        }
        assertTrue(colony.isBreedingSeason());
    }

    // ---------- action 1 : fonder une meute ----------

    @Test
    void aPackIsFoundedWhenSolitariesHaveAnAdultMaleAndAnAdultFemale() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf male = wolf("Male", 'M', Age.ADULT, 90);
        Werewolf female = wolf("Female", 'F', Age.ADULT, 80);
        Werewolf young = wolf("Young", 'M', Age.YOUNG, 20);
        welcome(enclosure, male, female, young);
        colony.foundNewPack();
        assertEquals(1, colony.getPacks().size());
        Pack pack = colony.getPacks().get(0);
        assertEquals(3, pack.getMembers().size());
        assertSame(male, pack.getAlphaMale());
        assertSame(female, pack.getAlphaFemale());
        assertTrue(colony.getSolitaries().isEmpty());
    }

    @Test
    void noPackIsFoundedWithoutAnAdultFemale() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        welcome(enclosure, wolf("Male", 'M', Age.ADULT, 90), wolf("Young", 'F', Age.YOUNG, 99));
        colony.foundNewPack();
        assertTrue(colony.getPacks().isEmpty());
    }

    @Test
    void noPackIsFoundedWithoutAnAdultMale() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        welcome(enclosure, wolf("Female", 'F', Age.ADULT, 90), wolf("Young", 'M', Age.YOUNG, 99));
        colony.foundNewPack();
        assertTrue(colony.getPacks().isEmpty());
    }

    // ---------- action 2 : naissances ----------

    @Test
    void aBabyIsBornInThePackAndInTheEnclosureWhenTheDrawIsLucky() {
        Setup s = new Setup();
        s.colony.breed(new FixedRandom(0.0));
        // With these draws, the litter has a single baby
        assertEquals(4, s.pack.getMembers().size());
        assertEquals(4, s.enclosure.getNumberOfCharacters());
    }

    @Test
    void noBabyIsBornWhenTheDrawIsUnlucky() {
        Setup s = new Setup();
        s.colony.breed(quiet());
        assertEquals(3, s.pack.getMembers().size());
        assertEquals(3, s.enclosure.getNumberOfCharacters());
    }

    @Test
    void aBabyRefusedByAFullEnclosureIsRemovedFromThePack() {
        Enclosure full = enclosure(3);
        Colony colony = new Colony(full);
        Werewolf male = wolf("Male", 'M', Age.ADULT, 100);
        Werewolf female = wolf("Female", 'F', Age.ADULT, 90);
        Werewolf third = wolf("Third", 'M', Age.YOUNG, 50);
        welcome(full, male, female, third);
        Pack pack = new Pack("l'enclos");
        pack.buildHierarchy(new ArrayList<>(List.of(male, female, third)));
        colony.addPack(pack);
        colony.breed(new FixedRandom(0.0));
        assertEquals(3, pack.getMembers().size());
        assertEquals(3, full.getNumberOfCharacters());
    }

    // ---------- action 3 : évolution de la hiérarchie ----------

    @Test
    void aChallengerStrongerThanTheAlphaMaleBecomesAlphaMale() {
        Setup s = new Setup();
        // The alpha male lost some dominations: the challenger now has the higher level
        loseDominations(s.alphaMale, 5);
        s.colony.evolveHierarchies(s.challengeOfAlphaMale(0.99));
        assertSame(s.challenger, s.pack.getAlphaMale());
        assertEquals(Werewolf.ALPHA, s.challenger.getRank());
        assertEquals('β', s.alphaMale.getRank());
        assertSame(s.alphaFemale, s.pack.getAlphaFemale());
    }

    @Test
    void aChallengerBeatenByTheAlphaMaleLeavesThePackWhenTheDrawIsLow() {
        Setup s = new Setup();
        s.colony.evolveHierarchies(s.challengeOfAlphaMale(0.0));
        assertFalse(s.pack.getMembers().contains(s.challenger));
        assertTrue(s.challenger.isLone());
        assertSame(s.alphaMale, s.pack.getAlphaMale());
    }

    @Test
    void aChallengerBeatenByTheAlphaMaleStaysWhenTheDrawIsHigh() {
        Setup s = new Setup();
        s.colony.evolveHierarchies(s.challengeOfAlphaMale(0.99));
        assertTrue(s.pack.getMembers().contains(s.challenger));
        assertSame(s.alphaMale, s.pack.getAlphaMale());
    }

    @Test
    void aYoungWolfNeverAttacks() {
        Setup s = new Setup();
        Werewolf young = wolf("Young", 'M', Age.YOUNG, 90);
        s.enclosure.welcomeCharacter(young);
        s.pack.addMember(young);
        s.pack.setRank(young, 'β');
        List<Werewolf> members = new ArrayList<>(s.pack.getMembers());
        s.colony.evolveHierarchies(new FixedRandom(0.99, members.indexOf(young), members.indexOf(s.alphaMale)));
        assertSame(s.alphaMale, s.pack.getAlphaMale());
        assertEquals(0, young.getDominationFactor());
    }

    @Test
    void aPackOfOneWolfDoesNotEvolve() {
        Colony colony = new Colony(enclosure(10));
        Pack pack = new Pack("l'enclos");
        pack.addMember(wolf("Solo", 'M', Age.ADULT, 50));
        colony.addPack(pack);
        assertDoesNotThrow(() -> colony.evolveHierarchies(quiet()));
    }

    @Test
    void anOmegaLeavesThePackWhenTheDrawIsLow() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf male = wolf("Male", 'M', Age.ADULT, 100);
        Werewolf female = wolf("Female", 'F', Age.ADULT, 100);
        Werewolf weak = wolf("Weak", 'M', Age.ADULT, 10);
        welcome(enclosure, male, female, weak);
        Pack pack = new Pack("l'enclos");
        pack.buildHierarchy(new ArrayList<>(List.of(male, female, weak)));
        colony.addPack(pack);
        assertTrue(weak.isOmega());
        colony.evolveHierarchies(new FixedRandom(0.0));
        assertTrue(weak.isLone());
        assertFalse(pack.getMembers().contains(weak));
    }

    // ---------- action 4 : vieillissement ----------

    @Test
    void wolvesGrowOlderWhenTheDrawIsLow() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf young = wolf("Young", 'M', Age.YOUNG, 20);
        welcome(enclosure, young);
        colony.ageWerewolves(new FixedRandom(0.0));
        assertNotEquals(Age.YOUNG, young.getAgeCategory());
    }

    @Test
    void wolvesStayTheSameAgeWhenTheDrawIsHigh() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf young = wolf("Young", 'M', Age.YOUNG, 20);
        welcome(enclosure, young);
        colony.ageWerewolves(quiet());
        assertEquals(Age.YOUNG, young.getAgeCategory());
    }

    // ---------- action 5 : hurlements ----------

    @Test
    void howlsDoNotBreakTheColony() {
        Setup s = new Setup();
        assertDoesNotThrow(() -> s.colony.exchangeHowls(new FixedRandom(0.0)));
        assertDoesNotThrow(() -> s.colony.exchangeHowls(quiet()));
    }

    // ---------- action 6 : transformation en humain ----------

    @Test
    void aWeakWerewolfLeavesTheEnclosureWhenItTurnsHuman() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf weak = wolf("Weak", 'M', Age.ADULT, 10);
        welcome(enclosure, weak);
        colony.transformWerewolves(new FixedRandom(0.0));
        assertEquals(0, enclosure.getNumberOfCharacters());
    }

    @Test
    void aVeryHighLevelWerewolfStaysWhenItTurnsHuman() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf strong = wolf("Strong", 'M', Age.ADULT, 1_000);
        welcome(enclosure, strong);
        colony.transformWerewolves(new FixedRandom(0.0));
        assertEquals(1, enclosure.getNumberOfCharacters());
    }

    @Test
    void aWerewolfThatTurnsHumanAlsoLeavesItsPack() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        Werewolf weak = wolf("Weak", 'M', Age.ADULT, 10);
        welcome(enclosure, weak);
        Pack pack = new Pack("l'enclos");
        pack.addMember(weak);
        colony.addPack(pack);
        colony.transformWerewolves(new FixedRandom(0.0));
        assertTrue(pack.getMembers().isEmpty());
        assertEquals(0, enclosure.getNumberOfCharacters());
    }

    @Test
    void nobodyTurnsHumanWhenTheDrawIsHigh() {
        Enclosure enclosure = enclosure(10);
        Colony colony = new Colony(enclosure);
        welcome(enclosure, wolf("Weak", 'M', Age.ADULT, 10));
        colony.transformWerewolves(quiet());
        assertEquals(1, enclosure.getNumberOfCharacters());
    }

    // ---------- entretien : passTime ----------

    @Test
    void aPackWhoseAlphaMaleLeftGetsANewCoupleAtTheEndOfTheTurn() {
        Setup s = new Setup();
        s.pack.removeMember(s.alphaMale);
        assertNull(s.pack.getLeadingCouple());
        s.colony.passTime(quiet());
        assertSame(s.challenger, s.pack.getAlphaMale());
        assertSame(s.alphaFemale, s.pack.getAlphaFemale());
    }

    @Test
    void aPackWithoutAdultFemaleStaysWithoutCouple() {
        Setup s = new Setup();
        s.pack.removeMember(s.alphaFemale);
        s.colony.passTime(quiet());
        assertNull(s.pack.getLeadingCouple());
    }

    @Test
    void anEmptyPackIsRemovedAtTheEndOfTheTurn() {
        Colony colony = new Colony(enclosure(10));
        colony.addPack(new Pack("l'enclos"));
        colony.passTime(quiet());
        assertTrue(colony.getPacks().isEmpty());
    }

    @Test
    void aPackWithMembersIsKeptAtTheEndOfTheTurn() {
        Setup s = new Setup();
        s.colony.passTime(quiet());
        assertEquals(1, s.colony.getPacks().size());
    }

    // ---------- affichage ----------

    @Test
    void theSummaryShowsThePacksAndTheSolitaries() {
        Setup s = new Setup();
        Werewolf lone = wolf("Lone", 'M', Age.ADULT, 50);
        s.enclosure.welcomeCharacter(lone);
        String summary = s.colony.getSummary();
        assertTrue(summary.contains("l'enclos"));
        assertTrue(summary.contains("Solitaire :"));
        assertTrue(summary.contains("Lone"));
    }
}
