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

    public Howl(HowlType type, Werewolf emitter) {
        if (type == null || emitter == null) {
            throw new IllegalArgumentException("A howl needs a type and an emitter.");
        }
        this.type = type;
        this.emitter = emitter;
    }

    public HowlType getType() {
        return type;
    }

    public Werewolf getEmitter() {
        return emitter;
    }

    public String getSummary() {
        return Colors.YELLOW + emitter.getName() + Colors.RESET + " : " + type.getLabel();
    }
}