package northpole.model.howl;

import northpole.model.character.Werewolf;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

/**
 * Decides who answers a howl and with which type of howl.
 * Answers never trigger other answers .
 *
 * @author Adam Mankai
 */
public class HowlExchange {

    /** Chance that a werewolf answers a domination howl by submitting. */
    public static final double SUBMISSION_CHANCE = 0.7;

    /** Chance that a werewolf from another pack answers a howl. */
    public static final double OUTSIDE_ANSWER_CHANCE = 0.2;

    /**
     * Answers of the pack members of the emitter, the emitter itself does not answer.
     * @return one answer per member other than the emitter
     */
    public List<Howl> packAnswers(Howl howl, Collection<Werewolf> packMembers, Random random) {
        List<Howl> answers = new ArrayList<>();
        for (Werewolf member : packMembers) {
            if (member != howl.getEmitter()) {
                answers.add(new Howl(chooseAnswerType(howl.getType(), random), member));
            }
        }
        return answers;
    }

    /**
     * Answers of werewolves that are not in the emitter's pack: each one answers by chance.
     */
    public List<Howl> outsideAnswers(Howl howl, Collection<Werewolf> listeners, Random random) {
        List<Howl> answers = new ArrayList<>();
        for (Werewolf listener : listeners) {
            if (random.nextDouble() < OUTSIDE_ANSWER_CHANCE) {
                answers.add(new Howl(chooseAnswerType(howl.getType(), random), listener));
            }
        }
        return answers;
    }

    /**
     * A domination howl gets a submission or an aggressiveness howl back, any other howl gets the same type.
     */
    private HowlType chooseAnswerType(HowlType received, Random random) {
        if (received == HowlType.DOMINATION) {
            if (random.nextDouble() < SUBMISSION_CHANCE) {
                return HowlType.SUBMISSION;
            }
            return HowlType.AGGRESSIVENESS;
        }
        return received;
    }
}