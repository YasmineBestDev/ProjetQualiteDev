package northpole.model.character;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;

/**
 * @author Adam Mankai, Djebir Yasmine
 */

public class LivingSnowmanTest {
    private LivingSnowman snowman;

    @BeforeEach
    void setUp(){
        snowman = new LivingSnowman("Olaf", 'M', 3); // Default Christmas magic is 50
    }

    @Test
    void livingSnowmanBehaveFantasticallyIncreasesMagic() {
        snowman.behaveFantastically();
        assertEquals(70, snowman.getChristmasMagicMetric());
    }

    @Test
    void snowmanMeltAtThreshold() {
        snowman.stayIndoors();
        snowman.stayIndoors();
        snowman.stayIndoors();
        assertTrue(snowman.isMelted());
    }

    @Test
    void snowmanDoesNotMelt() {
        snowman.stayIndoors();
        snowman.stayIndoors();
        assertFalse(snowman.isMelted());
    }

    @Test
    void leaveInIndoorsResetAt0() {
        snowman.stayIndoors();
        snowman.stayIndoors();
        snowman.leaveIndoors();
        snowman.stayIndoors();
        snowman.stayIndoors();
        assertFalse(snowman.isMelted());
    }

    @Test
    void makesASound(){
        assertEquals(snowman.makeASound(), "chrrr... il fait tellement chaud ici");
    }
}
