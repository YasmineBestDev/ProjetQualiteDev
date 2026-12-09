package northpole.model.pack;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import northpole.model.character.Age;
import northpole.model.character.Werewolf;
import org.junit.jupiter.api.Test;

class PackTest {

    // Très impétueux : un loup peut s'attaquer à n'importe quelle cible
    private static final int IMPULSIVENESS = 10_000;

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

    /** Makes the wolf lose several dominations against a much stronger lone wolf. */
    private static void loseDominations(Werewolf w, int times) {
        Werewolf titan = wolf("Titan", 'M', Age.ADULT, 9_000);
        for (int i = 0; i < times; i++) {
            assertFalse(w.dominate(titan));
        }
    }

    /**
     * A pack whose hierarchy is built. The strengths are chosen so that the result
     * does not depend on the exact value of the constants of Pack:
     * alpha couple 100 / 98, one weak adult (omega), ordinary wolves 85, 82, 80, 78
     * (same rank) and 30 (a lower rank).
     */
    private static final class Group {
        final Werewolf alphaMale = wolf("Alpha", 'M', Age.ADULT, 100);
        final Werewolf alphaFemale = wolf("Alphine", 'F', Age.ADULT, 98);
        final Werewolf weakMale = wolf("Weak", 'M', Age.ADULT, 20);
        final Werewolf challenger = wolf("Challenger", 'M', Age.ADULT, 85);
        final Werewolf secondFemale = wolf("Second", 'F', Age.ADULT, 82);
        final Werewolf youngA = wolf("YoungA", 'M', Age.YOUNG, 80);
        final Werewolf youngB = wolf("YoungB", 'F', Age.YOUNG, 78);
        final Werewolf youngC = wolf("YoungC", 'M', Age.YOUNG, 30);
        final Pack pack = new Pack("forest");

        Group() {
            pack.buildHierarchy(new ArrayList<>(List.of(alphaMale, alphaFemale, weakMale,
                    challenger, secondFemale, youngA, youngB, youngC)));
        }
    }

    // ---------- constructeur et lecture ----------

    @Test
    void invalidLocationIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Pack(null));
        assertThrows(IllegalArgumentException.class, () -> new Pack("   "));
    }

    @Test
    void newPackIsEmpty() {
        Pack pack = new Pack("forest");
        assertEquals("forest", pack.getLocation());
        assertTrue(pack.getMembers().isEmpty());
        assertNull(pack.getLeadingCouple());
        assertNull(pack.getAlphaMale());
        assertNull(pack.getAlphaFemale());
    }

    @Test
    void membersListCannotBeModifiedFromOutside() {
        Group g = new Group();
        assertThrows(UnsupportedOperationException.class, () -> g.pack.getMembers().clear());
    }

    // ---------- addMember / removeMember ----------

    @Test
    void addMemberAddsTheWolfWithoutRank() {
        Pack pack = new Pack("forest");
        Werewolf w = wolf("Solo", 'M', Age.ADULT, 50);
        pack.addMember(w);
        assertTrue(pack.getMembers().contains(w));
        assertFalse(w.isLone());
        assertEquals(Werewolf.NO_RANK, w.getRank());
    }

    @Test
    void addMemberRefusesTheSameWolfTwice() {
        Pack pack = new Pack("forest");
        Werewolf w = wolf("Solo", 'M', Age.ADULT, 50);
        pack.addMember(w);
        assertThrows(IllegalArgumentException.class, () -> pack.addMember(w));
        assertEquals(1, pack.getMembers().size());
    }

    @Test
    void addMemberRefusesAWolfOfAnotherPack() {
        Werewolf w = wolf("Solo", 'M', Age.ADULT, 50);
        new Pack("forest").addMember(w);
        assertThrows(IllegalArgumentException.class, () -> new Pack("mountain").addMember(w));
    }

    @Test
    void addMemberRefusesNull() {
        assertThrows(IllegalArgumentException.class, () -> new Pack("forest").addMember(null));
    }

    @Test
    void removeMemberTakesTheWolfOutAndClearsItsRank() {
        Group g = new Group();
        g.pack.removeMember(g.youngA);
        assertFalse(g.pack.getMembers().contains(g.youngA));
        assertTrue(g.youngA.isLone());
        assertEquals(Werewolf.NO_RANK, g.youngA.getRank());
    }

    @Test
    void removeMemberRefusesAWolfThatIsNotInside() {
        Pack pack = new Pack("forest");
        assertThrows(IllegalArgumentException.class,
                () -> pack.removeMember(wolf("Stranger", 'M', Age.ADULT, 50)));
        assertThrows(IllegalArgumentException.class, () -> pack.removeMember(null));
    }

    @Test
    void removingAnAlphaRemovesTheCouple() {
        Group g = new Group();
        g.pack.removeMember(g.alphaMale);
        assertNull(g.pack.getLeadingCouple());
        assertNull(g.pack.getAlphaFemale());
    }

    // ---------- setRank / declareOmega ----------

    @Test
    void setRankGivesTheRank() {
        Pack pack = new Pack("forest");
        Werewolf w = wolf("Solo", 'M', Age.ADULT, 50);
        pack.addMember(w);
        pack.setRank(w, 'δ');
        assertEquals('δ', w.getRank());
    }

    @Test
    void setRankRefusesAnUnknownRankAndAStranger() {
        Pack pack = new Pack("forest");
        Werewolf member = wolf("Solo", 'M', Age.ADULT, 50);
        pack.addMember(member);
        assertThrows(IllegalArgumentException.class, () -> pack.setRank(member, 'x'));
        assertThrows(IllegalArgumentException.class,
                () -> pack.setRank(wolf("Stranger", 'M', Age.ADULT, 50), 'β'));
        assertThrows(IllegalArgumentException.class, () -> pack.setRank(null, 'β'));
    }

    @Test
    void declareOmegaMakesAnAdultOmega() {
        Group g = new Group();
        g.pack.declareOmega(g.challenger);
        assertTrue(g.challenger.isOmega());
    }

    @Test
    void declareOmegaRefusesAYoungWolfAnAlphaAndAStranger() {
        Group g = new Group();
        assertThrows(IllegalArgumentException.class, () -> g.pack.declareOmega(g.youngA));
        assertThrows(IllegalArgumentException.class, () -> g.pack.declareOmega(g.alphaMale));
        assertThrows(IllegalArgumentException.class, () -> g.pack.declareOmega(g.alphaFemale));
        assertThrows(IllegalArgumentException.class,
                () -> g.pack.declareOmega(wolf("Stranger", 'M', Age.ADULT, 50)));
    }

    // ---------- buildHierarchy ----------

    @Test
    void theAlphaCoupleIsTheStrongestAdultMaleAndFemale() {
        Group g = new Group();
        assertSame(g.alphaMale, g.pack.getAlphaMale());
        assertSame(g.alphaFemale, g.pack.getAlphaFemale());
        assertEquals(Werewolf.ALPHA, g.alphaMale.getRank());
        assertEquals(Werewolf.ALPHA, g.alphaFemale.getRank());
    }

    @Test
    void aStrongYoungWolfIsNeverAlpha() {
        Werewolf adultMale = wolf("Adult", 'M', Age.ADULT, 50);
        Werewolf adultFemale = wolf("Female", 'F', Age.ADULT, 50);
        Werewolf strongYoung = wolf("Young", 'M', Age.YOUNG, 500);
        Pack pack = new Pack("forest");
        pack.buildHierarchy(new ArrayList<>(List.of(adultMale, adultFemale, strongYoung)));
        assertSame(adultMale, pack.getAlphaMale());
    }

    @Test
    void everyMemberHasARank() {
        Group g = new Group();
        assertEquals(8, g.pack.getMembers().size());
        for (Werewolf w : g.pack.getMembers()) {
            assertNotEquals(Werewolf.NO_RANK, w.getRank());
        }
    }

    @Test
    void aWeakAdultBecomesOmega() {
        Group g = new Group();
        assertTrue(g.weakMale.isOmega());
    }

    @Test
    void aYoungWolfIsNeverOmega() {
        Group g = new Group();
        assertFalse(g.youngC.isOmega());
    }

    @Test
    void wolvesOfSimilarStrengthShareARank() {
        Group g = new Group();
        assertEquals(g.youngA.getRank(), g.youngB.getRank());
    }

    @Test
    void aBigStrengthGapOpensALowerRank() {
        Group g = new Group();
        assertTrue(g.youngC.getRank() > g.youngA.getRank());
    }

    @Test
    void notEveryRankHasToBeOccupied() {
        Werewolf male = wolf("Male", 'M', Age.ADULT, 90);
        Werewolf female = wolf("Female", 'F', Age.ADULT, 90);
        Werewolf weak = wolf("Weak", 'M', Age.ADULT, 10);
        Pack pack = new Pack("forest");
        pack.buildHierarchy(new ArrayList<>(List.of(male, female, weak)));
        assertEquals(Werewolf.ALPHA, male.getRank());
        assertEquals(Werewolf.OMEGA, weak.getRank());
        for (Werewolf w : pack.getMembers()) {
            assertNotEquals('β', w.getRank());
        }
    }

    @Test
    void buildHierarchyRefusesAGroupWithoutAdultFemaleAndLeavesThePackUnchanged() {
        Werewolf male = wolf("Male", 'M', Age.ADULT, 90);
        Werewolf youngFemale = wolf("Young", 'F', Age.YOUNG, 99);
        Pack pack = new Pack("forest");
        assertThrows(IllegalArgumentException.class,
                () -> pack.buildHierarchy(new ArrayList<>(List.of(male, youngFemale))));
        assertTrue(pack.getMembers().isEmpty());
        assertTrue(male.isLone());
    }

    @Test
    void buildHierarchyRefusesInvalidGroups() {
        Pack pack = new Pack("forest");
        Werewolf male = wolf("Male", 'M', Age.ADULT, 50);
        Werewolf female = wolf("Female", 'F', Age.ADULT, 50);
        assertThrows(IllegalArgumentException.class, () -> pack.buildHierarchy(null));
        assertThrows(IllegalArgumentException.class, () -> pack.buildHierarchy(new ArrayList<>()));
        assertThrows(IllegalArgumentException.class,
                () -> pack.buildHierarchy(new ArrayList<>(List.of(male, male, female))));
        assertThrows(IllegalArgumentException.class,
                () -> pack.buildHierarchy(new ArrayList<>(Arrays.asList(male, null))));
        Group other = new Group();
        assertThrows(IllegalArgumentException.class,
                () -> pack.buildHierarchy(new ArrayList<>(List.of(other.alphaMale, female))));
    }

    @Test
    void buildHierarchyRefusesAPackThatAlreadyHasMembers() {
        Group g = new Group();
        List<Werewolf> newcomers = new ArrayList<>(List.of(
                wolf("Male", 'M', Age.ADULT, 50), wolf("Female", 'F', Age.ADULT, 50)));
        assertThrows(IllegalStateException.class, () -> g.pack.buildHierarchy(newcomers));
    }

    // ---------- formCouple ----------

    @Test
    void formCoupleMakesTheChallengerAlphaAndTheFormerMaleTakesHisRank() {
        Group g = new Group();
        char challengerRank = g.challenger.getRank();
        g.pack.formCouple(g.challenger);
        assertSame(g.challenger, g.pack.getAlphaMale());
        assertEquals(Werewolf.ALPHA, g.challenger.getRank());
        assertEquals(challengerRank, g.alphaMale.getRank());
    }

    @Test
    void formCoupleGivesTheSameResultWhenTheDominationAlreadySwappedTheRanks() {
        Group g = new Group();
        char challengerRank = g.challenger.getRank();
        g.pack.setRank(g.challenger, Werewolf.ALPHA);
        g.pack.setRank(g.alphaMale, challengerRank);
        g.pack.formCouple(g.challenger);
        assertSame(g.challenger, g.pack.getAlphaMale());
        assertEquals(challengerRank, g.alphaMale.getRank());
    }

    @Test
    void afterFormCoupleThereAreExactlyTwoAlphas() {
        Group g = new Group();
        g.pack.formCouple(g.challenger);
        long alphas = g.pack.getMembers().stream().filter(Werewolf::isAlpha).count();
        assertEquals(2L, alphas);
    }

    @Test
    void theFormerAlphaFemaleStaysAlphaWhenSheHasTheHighestLevel() {
        Group g = new Group();
        g.pack.formCouple(g.challenger);
        assertSame(g.alphaFemale, g.pack.getAlphaFemale());
        assertEquals(Werewolf.ALPHA, g.alphaFemale.getRank());
    }

    @Test
    void aDeposedFemaleTakesTheRankOfTheFormerMale() {
        Group g = new Group();
        // The alpha female loses so many dominations that another female has a higher level
        loseDominations(g.alphaFemale, 40);
        // A rank other than β, so that the result differs from the widow rule (down to β)
        g.pack.setRank(g.challenger, 'δ');
        char challengerRank = g.challenger.getRank();
        g.pack.formCouple(g.challenger);
        assertSame(g.secondFemale, g.pack.getAlphaFemale());
        assertEquals(Werewolf.ALPHA, g.secondFemale.getRank());
        assertEquals(challengerRank, g.alphaFemale.getRank());
    }

    @Test
    void formCoupleRepairsAPackWhoseAlphaMaleLeft() {
        Group g = new Group();
        g.pack.removeMember(g.alphaMale);
        g.pack.formCouple(g.challenger);
        assertSame(g.challenger, g.pack.getAlphaMale());
        assertSame(g.alphaFemale, g.pack.getAlphaFemale());
    }

    @Test
    void formCoupleRefusesAWolfThatCannotBeAlphaMale() {
        Group g = new Group();
        assertThrows(IllegalArgumentException.class, () -> g.pack.formCouple(g.secondFemale));
        assertThrows(IllegalArgumentException.class, () -> g.pack.formCouple(g.youngA));
        assertThrows(IllegalArgumentException.class, () -> g.pack.formCouple(null));
        assertThrows(IllegalArgumentException.class,
                () -> g.pack.formCouple(wolf("Stranger", 'M', Age.ADULT, 50)));
    }

    @Test
    void formCoupleRefusesTheCurrentAlphaMale() {
        Group g = new Group();
        assertThrows(IllegalArgumentException.class, () -> g.pack.formCouple(g.alphaMale));
    }

    @Test
    void formCoupleFailsWhenThePackHasNoAdultFemale() {
        Group g = new Group();
        g.pack.removeMember(g.alphaFemale);
        g.pack.removeMember(g.secondFemale);
        assertThrows(IllegalStateException.class, () -> g.pack.formCouple(g.challenger));
    }

    // ---------- reproduce ----------

    @Test
    void reproduceWithoutCoupleGivesNobody() {
        assertTrue(new Pack("forest").reproduce(new Random(1)).isEmpty());
    }

    @Test
    void reproduceAddsTheLitterToThePack() {
        Group g = new Group();
        int before = g.pack.getMembers().size();
        List<Werewolf> litter = g.pack.reproduce(new Random(1));
        assertTrue(litter.size() >= Couple.MIN_BABIES && litter.size() <= Couple.MAX_BABIES);
        assertEquals(before + litter.size(), g.pack.getMembers().size());
        for (Werewolf baby : litter) {
            assertTrue(g.pack.getMembers().contains(baby));
            assertFalse(baby.isLone());
        }
    }

    @Test
    void theLitterIsBetaWhenThePackHasNoBeta() {
        Pack pack = new Pack("forest");
        pack.buildHierarchy(new ArrayList<>(List.of(
                wolf("Male", 'M', Age.ADULT, 90), wolf("Female", 'F', Age.ADULT, 80))));
        for (Werewolf baby : pack.reproduce(new Random(1))) {
            assertEquals('β', baby.getRank());
        }
    }

    @Test
    void theLitterIsGammaWhenThePackHasABeta() {
        Group g = new Group();
        assertTrue(g.pack.getMembers().stream().anyMatch(w -> w.getRank() == 'β'));
        for (Werewolf baby : g.pack.reproduce(new Random(1))) {
            assertEquals('γ', baby.getRank());
        }
    }

    // ---------- decreaseRanks ----------

    @Test
    void decreaseRanksChangesNothingWhenTheDominationFactorIsNormal() {
        Group g = new Group();
        List<Character> before = new ArrayList<>();
        for (Werewolf w : g.pack.getMembers()) {
            before.add(w.getRank());
        }
        g.pack.decreaseRanks();
        List<Character> after = new ArrayList<>();
        for (Werewolf w : g.pack.getMembers()) {
            after.add(w.getRank());
        }
        assertEquals(before, after);
    }

    @Test
    void aWolfWithALowDominationFactorLosesOneRankAndItsFactorIsReset() {
        Group g = new Group();
        // Precondition: two males share a rank, so youngA is not the last male of it
        char rank = g.youngA.getRank();
        assertEquals(rank, g.challenger.getRank());
        loseDominations(g.youngA, 5);
        g.pack.decreaseRanks();
        assertEquals((char) (rank + 1), g.youngA.getRank());
        assertEquals(0, g.youngA.getDominationFactor());
    }

    @Test
    void theLastWolfOfASexAtARankKeepsIt() {
        Group g = new Group();
        // youngC is the only wolf of its rank
        char rank = g.youngC.getRank();
        loseDominations(g.youngC, 5);
        g.pack.decreaseRanks();
        assertEquals(rank, g.youngC.getRank());
    }

    @Test
    void theAlphaCoupleAndTheOmegasNeverLoseARank() {
        Group g = new Group();
        loseDominations(g.alphaMale, 5);
        loseDominations(g.weakMale, 5);
        g.pack.decreaseRanks();
        assertEquals(Werewolf.ALPHA, g.alphaMale.getRank());
        assertEquals(Werewolf.OMEGA, g.weakMale.getRank());
    }

    // ---------- affichage ----------

    @Test
    void toStringMentionsTheLocationWithAndWithoutCouple() {
        Pack empty = new Pack("forest");
        assertTrue(empty.toString().contains("forest"));
        assertTrue(empty.toString().contains("aucun"));
        Group g = new Group();
        assertTrue(g.pack.toString().contains("forest"));
        assertTrue(g.pack.toString().contains(g.alphaMale.getName()));
    }

    @Test
    void rankingListsAlphaBeforeOmega() {
        String ranking = new Group().pack.ranking();
        assertTrue(ranking.indexOf('α') >= 0);
        assertTrue(ranking.indexOf('α') < ranking.indexOf('ω'));
    }

    @Test
    void toStringMembersListsEveryMember() {
        Group g = new Group();
        String members = g.pack.toStringMembers();
        for (Werewolf w : g.pack.getMembers()) {
            assertTrue(members.contains(w.getName()));
        }
    }
}
