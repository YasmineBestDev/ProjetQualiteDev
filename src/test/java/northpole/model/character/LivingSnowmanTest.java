package northpole.model.character;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LivingSnowmanTest {

    @Test
    void snowmanMeltAtThreshold() {
        LivingSnowman snowman = new LivingSnowman("Olaf", 'M', 3);
        snowman.stayIndoors();
        snowman.stayIndoors();
        snowman.stayIndoors();
        assertTrue(snowman.isMelted());
    }

    @Test
    void snowmanDoesNotMelt() {
        LivingSnowman snowman = new LivingSnowman("Olaf", 'M', 3);
        snowman.stayIndoors();
        snowman.stayIndoors();
        assertFalse(snowman.isMelted());
    }

    @Test
    void leavinIndoorsResetAt0() {
        LivingSnowman snowman = new LivingSnowman("Olaf", 'M', 3);
        snowman.stayIndoors();
        snowman.stayIndoors();
        snowman.leaveIndoors();
        snowman.stayIndoors();
        snowman.stayIndoors();
        assertFalse(snowman.isMelted());
    }

}
