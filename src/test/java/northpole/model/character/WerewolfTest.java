package northpole.model.character;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;

/**
 * @author Yasmine Djebir, Adam Mankai
 */

public class WerewolfTest {
    Werewolf wolf;

    @BeforeEach
    void setUp(){
        wolf = new Werewolf("Karl", 'M', 21); // Default Christmas magic is 50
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
}
