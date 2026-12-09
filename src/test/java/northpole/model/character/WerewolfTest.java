package northpole.model.character;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Unit tests for {@link Werewolf}.
 *
 * @author Yasmine Djebir, Adam Mankai
 */
public class WerewolfTest {
    Werewolf wolf;

    @BeforeEach
    void setUp(){
        wolf = new Werewolf("Karl", 'M', 21); // Default Christmas magic is 50
    }

    /** A Random that always gives the same number: 0.0 means "the event always happens". */
    private static Random fixedRandom(double value) {
        return new Random() {
            @Override
            public double nextDouble() {
                return value;
            }
        };
    }

    /** An adult werewolf (20 years old) without impulsiveness, with the given strength and rank. */
    private Werewolf createWolf(String name, char gender, int strength, char rank) {
        Werewolf werewolf = new Werewolf(name, gender, 20, strength, 0);
        werewolf.setRank(rank);
        return werewolf;
    }

    @Test
    void behaveFantasticallyIncreasesMagic() {
        Werewolf wolf = new Werewolf("Remus", 'M', 40);
        wolf.behaveFantastically();
        assertEquals(70, wolf.getChristmasMagicMetric());
    }

    @Test
    void makesASound(){
        assertEquals(wolf.makeASound(), "AOUUUUUUU !!");
    }

    @Test
    void levelIsComputedFromAgeStrengthAndRank() {
        // 20 (adulte) + 60 (force) + 0 (dominations) + 20 points de rang ε x 2 = 120
        Werewolf werewolf = createWolf("Fenrir", 'M', 60, 'ε');

        assertEquals(120, werewolf.getLevel());
    }

    @Test
    void dominationSwapsTheRanksAndCountsTheDominations() {
        Werewolf aggressor = createWolf("Fenrir", 'M', 80, 'δ');
        Werewolf target = createWolf("Rex", 'M', 60, 'γ');

        boolean success = aggressor.dominate(target);

        assertTrue(success);
        assertEquals('γ', aggressor.getRank());
        assertEquals('δ', target.getRank());
        assertEquals(1, aggressor.getDominationsExercised());
        assertEquals(1, target.getDominationsSuffered());
    }

    @Test
    void aStrongerTargetRepelsTheAggressor() {
        Werewolf aggressor = createWolf("Fenrir", 'M', 60, 'δ');
        Werewolf target = createWolf("Rex", 'M', 60, 'β');

        boolean success = aggressor.dominate(target);

        assertFalse(success);
        assertEquals('δ', aggressor.getRank());
        assertEquals(1, aggressor.getDominationsSuffered());
    }

    @Test
    void cannotDominateTheAlphaFemale() {
        Werewolf aggressor = createWolf("Fenrir", 'M', 80, 'δ');
        Werewolf alphaFemale = createWolf("Luna", 'F', 40, 'α');

        assertFalse(aggressor.canTryToDominate(alphaFemale));
    }

    @Test
    void cannotTryToDominateAMuchStrongerTarget() {
        Werewolf aggressor = createWolf("Fenrir", 'M', 40, 'δ');
        Werewolf target = createWolf("Rex", 'M', 60, 'β');

        assertFalse(aggressor.canTryToDominate(target));
    }

    @Test
    void aRestingWerewolfCannotHear() {
        Werewolf werewolf = createWolf("Fenrir", 'M', 50, 'β');
        werewolf.setIsResting(true);

        assertFalse(werewolf.canHear());
    }

    @Test
    void lowerRankMovesOneLetterDown() {
        Werewolf werewolf = createWolf("Rex", 'M', 50, 'β');

        werewolf.lowerRank();

        assertEquals('γ', werewolf.getRank());
    }

    @Test
    void lowerRankNeverGoesDownToOmega() {
        Werewolf werewolf = createWolf("Rex", 'M', 50, 'ψ');

        werewolf.lowerRank();

        assertEquals('ψ', werewolf.getRank());
    }

    @Test
    void aWeakWerewolfLeavesWhenTurningHuman() {
        Werewolf weak = new Werewolf("Rex", 'M', 20, 10, 0);

        // 0.0 : le hasard donne toujours "ça arrive"
        assertTrue(weak.goHuman(fixedRandom(0.0)));
    }

    @Test
    void aStrongAlphaStaysWhenTurningHuman() {
        Werewolf strong = createWolf("Fenrir", 'M', 150, 'α');

        assertFalse(strong.goHuman(fixedRandom(0.0)));
    }
}