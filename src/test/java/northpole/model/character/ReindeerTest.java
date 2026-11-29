package northpole.model.character;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;

/**
 * @author Yasmine Djebir
 */

public class ReindeerTest {
    private Reindeer reindeer;

    @BeforeEach
    void setUp(){
        reindeer = new Reindeer("Gari", 'M', 11); // Default Christmas magic is 50
    }

    @Test
    void makesASound(){
        assertEquals(reindeer.makeASound(), "Dring Dring !");
    }

}
