package northpole.model.howl;

import northpole.model.character.Werewolf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

/**
 * Decides who answers a howl and with which type of howl.
 * An answer never triggers another answer.
 *
 * @author Adam Mankai
 */
public class HowlExchange {

    /** Chance that a werewolf answers a domination howl by submitting. */
    public static final double SUBMISSION_CHANCE = 0.6;

    /** Chance that a werewolf from another pack answers a howl. */
    public static final double OUTSIDE_ANSWER_CHANCE = 0.3;

    /**
     * Gives the answers of the pack members of the emitter. The emitter itself does not answer.
     *
     * @param howl        the howl that was emitted
     * @param packMembers the members of the pack of the emitter
     * @param random      the source of randomness
     * @return one answer per member other than the emitter
     */
    public List<Howl> packAnswers(Howl howl, Collection<Werewolf> packMembers, Random random) {
        List<Howl> answers = new ArrayList<>();
        for (Werewolf member : packMembers) {
            // Celui qui hurle ne se répond pas à lui-même
            if (member != howl.getEmitter()) {
                answers.add(new Howl(chooseAnswerType(howl.getType(), random), member));
            }
        }
        return answers;
    }

    /**
     * Gives the answers of the werewolves that are not in the pack of the emitter.
     * Each one answers by chance.
     *
     * @param howl      the howl that was emitted
     * @param listeners the werewolves of the other packs
     * @param random    the source of randomness
     * @return the answers of the werewolves that chose to answer
     */
    public List<Howl> outsideAnswers(Howl howl, Collection<Werewolf> listeners, Random random) {
        List<Howl> answers = new ArrayList<>();
        for (Werewolf listener : listeners) {
            // Chaque loup extérieur tire au sort : il répond une fois sur cinq
            if (random.nextDouble() < OUTSIDE_ANSWER_CHANCE) {
                answers.add(new Howl(chooseAnswerType(howl.getType(), random), listener));
            }
        }
        return answers;
    }

    /**
     * A domination howl gets a submission or an aggressiveness howl back.
     * Any other howl gets the same type back.
     */
    private HowlType chooseAnswerType(HowlType received, Random random) {
        if (received == HowlType.DOMINATION) {
            // Sept fois sur dix on se soumet, sinon on répond avec agressivité
            if (random.nextDouble() < SUBMISSION_CHANCE) {
                return HowlType.SUBMISSION;
            }
            return HowlType.AGGRESSIVENESS;
        }
        return received;
    }
}