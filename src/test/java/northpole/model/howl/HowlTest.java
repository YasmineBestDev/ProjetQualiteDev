package northpole.model.howl;

import northpole.model.character.Werewolf;
import northpole.model.howl.HowlType;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * @author Adam Mankai
 */
class HowlTest {

    @Test
    void howlKeepsItsTypeAndItsEmitter() {
        Werewolf fenrir = new Werewolf("Fenrir", 'M', 40);

        Howl howl = new Howl(HowlType.DOMINATION, fenrir);

        assertEquals(HowlType.DOMINATION, howl.getType());
        assertSame(fenrir, howl.getEmitter());
    }

    @Test
    void getSummaryShowsEmitterNameAndHowlLabel() {
        Howl howl = new Howl(HowlType.DOMINATION, new Werewolf("Fenrir", 'M', 40));

        assertEquals("Fenrir : hurlement de domination", howl.getSummary());
    }

    @Test
    void howlWithoutTypeIsRefused() {
        Werewolf fenrir = new Werewolf("Fenrir", 'M', 40);

        assertThrows(IllegalArgumentException.class, () -> new Howl(null, fenrir));
    }

    @Test
    void howlWithoutEmitterIsRefused() {
        assertThrows(IllegalArgumentException.class, () -> new Howl(HowlType.PACK, null));
    }

    @Test
    void everyHowlTypeHasALabel() {
        assertEquals("hurlement de meute", HowlType.PACK.getLabel());
        assertEquals("hurlement de soumission", HowlType.SUBMISSION.getLabel());
        assertEquals("hurlement d'agressivité", HowlType.AGGRESSIVENESS.getLabel());
    }
}