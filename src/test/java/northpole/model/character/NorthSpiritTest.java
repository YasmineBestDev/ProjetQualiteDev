package northpole.model.character;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;

/**
 * @author Yasmine Djebir, Adam Mankai
 */

public class NorthSpiritTest {
    private NorthSpirit northSpirit;

    @BeforeEach
    void setUp(){
        northSpirit = new NorthSpirit("Boreas", 'F', 8); // Default Christmas magic is 50
    }

    @Test
    void behaveFantasticallyIncreasesMagic() {
        northSpirit.behaveFantastically();
        assertEquals(70, northSpirit.getChristmasMagicMetric());
    }

    @Test
    void makesASound(){
        assertEquals(northSpirit.makeASound(), "Whouuuuuu...!");
    }

}
