package northpole.model.character;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
/**
 * @author Adam Mankai
 */
public class VisitingChildTest {

    @Test
    void entertainIncreaseChristmasMagic() {
        VisitingChild child = new VisitingChild("Paul Atreides", 'M', 10);
        child.entertain();
        assertEquals(60, child.getChristmasMagicMetric());
    }

    @Test
    void increaseChristmasMagicTwice() {
        VisitingChild child = new VisitingChild("Paul Atreides", 'M', 10);
        child.increaseChristmasMagic(10);
        assertEquals(70, child.getChristmasMagicMetric());
    }
}
