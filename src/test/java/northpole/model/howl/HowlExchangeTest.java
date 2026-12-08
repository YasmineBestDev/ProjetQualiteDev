package northpole.model.howl;

import northpole.model.character.Werewolf;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Tests of the howl exchanges.
 *
 * @author Adam Mankai
 */
class HowlExchangeTest {

    private HowlExchange exchange;
    private Werewolf fenrir;
    private Werewolf luna;
    private Werewolf rex;

    @BeforeEach
    void setUp() {
        exchange = new HowlExchange();
        fenrir = new Werewolf("Fenrir", 'M', 8);
        luna = new Werewolf("Luna", 'F', 6);
        rex = new Werewolf("Rex", 'M', 7);
    }

    private static Random fixedRandom(double value) {
        return new Random() {
            @Override
            public double nextDouble() {
                return value;
            }
        };
    }

    @Test
    void packAnswersExcludesTheEmitter() {
        Howl howl = new Howl(HowlType.PACK, fenrir);
        List<Howl> answers = exchange.packAnswers(howl, List.of(fenrir, luna, rex), fixedRandom(0.5));
        assertEquals(2, answers.size());
        for (Howl answer : answers) {
            assertTrue(answer.getEmitter() != fenrir);
        }
    }

    @Test
    void packHowlIsAnsweredWithTheSameType() {
        Howl howl = new Howl(HowlType.PACK, fenrir);
        List<Howl> answers = exchange.packAnswers(howl, List.of(fenrir, luna, rex), fixedRandom(0.5));
        for (Howl answer : answers) {
            assertEquals(HowlType.PACK, answer.getType());
        }
    }

    @Test
    void dominationIsAnsweredBySubmissionWhenRandomIsLow() {
        Howl howl = new Howl(HowlType.DOMINATION, fenrir);
        List<Howl> answers = exchange.packAnswers(howl, List.of(fenrir, luna), fixedRandom(0.0));
        assertEquals(HowlType.SUBMISSION, answers.get(0).getType());
    }

    @Test
    void dominationIsAnsweredByAggressivenessWhenRandomIsHigh() {
        Howl howl = new Howl(HowlType.DOMINATION, fenrir);
        List<Howl> answers = exchange.packAnswers(howl, List.of(fenrir, luna), fixedRandom(0.99));
        assertEquals(HowlType.AGGRESSIVENESS, answers.get(0).getType());
    }

    @Test
    void aloneEmitterGetsNoPackAnswer() {
        Howl howl = new Howl(HowlType.PACK, fenrir);
        assertTrue(exchange.packAnswers(howl, List.of(fenrir), fixedRandom(0.0)).isEmpty());
    }

    @Test
    void outsidersAnswerWhenRandomIsLow() {
        Howl howl = new Howl(HowlType.PACK, fenrir);
        List<Howl> answers = exchange.outsideAnswers(howl, List.of(luna, rex), fixedRandom(0.0));
        assertEquals(2, answers.size());
    }

    @Test
    void outsidersStaySilentWhenRandomIsHigh() {
        Howl howl = new Howl(HowlType.PACK, fenrir);
        assertTrue(exchange.outsideAnswers(howl, List.of(luna, rex), fixedRandom(0.99)).isEmpty());
    }
}