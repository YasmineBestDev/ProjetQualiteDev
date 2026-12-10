package northpole.model.howl;

import northpole.model.character.Werewolf;
import northpole.model.colors.*;

/**
 * A howl emitted by a lycanthrope.
 *
 * @author Adam Mankai
 */
public class Howl {

    private final HowlType type;
    private final Werewolf emitter;

    /**
     * Creates a howl.
     *
     * @param type    the type of the howl
     * @param emitter the werewolf that howls
     * @throws IllegalArgumentException if the type or the emitter is null
     */
    public Howl(HowlType type, Werewolf emitter) {
        if (type == null || emitter == null) {
            throw new IllegalArgumentException("A howl needs a type and an emitter.");
        }
        this.type = type;
        this.emitter = emitter;
    }

    /**
     * Returns the type of the howl.
     *
     * @return the type
     */
    public HowlType getType() {
        return type;
    }

    /**
     * Returns the werewolf that howled.
     *
     * @return the emitter
     */
    public Werewolf getEmitter() {
        return emitter;
    }

    /**
     * Returns a short text with the name of the emitter and the kind of howl.
     *
     * @return the text, for example "gabouCri : hurlement de meute"
     */
    public String getSummary() {
        return Colors.YELLOW + emitter.getName() + Colors.RESET + " : " + type.getLabel();
    }
}