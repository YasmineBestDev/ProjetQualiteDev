package northpole.model.character;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Adam Mankai
 */

class ChristmasFairyTest {
    private ChristmasFairy fairy;

    @BeforeEach
    void setUp(){
        fairy = new ChristmasFairy("Layla", 'F', 8); // Default Christmas magic is 50
    }

    @Test
    void workIncreasesMagic() {
        fairy.work();
        assertEquals(55, fairy.getChristmasMagicMetric());
    }

    @Test
    void behaveFantasticallyIncreasesMagic() {
        fairy.behaveFantastically();
        assertEquals(70, fairy.getChristmasMagicMetric());
    }

    @Test
    void makesASound(){
        assertEquals(fairy.makeASound(), "Cling Cling !");
    }

}