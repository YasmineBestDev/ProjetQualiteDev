package northpole.model.character;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;

/**
 * @author Adam Mankai, Yasmine Djebir
 */

public class VisitingChildTest {
    VisitingChild child = new VisitingChild("Paul Atreides", 'M', 10);

    @BeforeEach
    void setUp(){
        child = new VisitingChild("Gari", 'M', 11); // Default Christmas magic is 50
    }

    @Test
    void entertainIncreaseChristmasMagic() {
        child.entertain();
        assertEquals(60, child.getChristmasMagicMetric());
    }

    @Test
    void increaseChristmasMagicTwice() {
        child.increaseChristmasMagic(10);
        assertEquals(70, child.getChristmasMagicMetric());
    }

    @Test
    void makesASound(){
        assertEquals(child.makeASound(), "Père Noel !!!!");
    }
}
