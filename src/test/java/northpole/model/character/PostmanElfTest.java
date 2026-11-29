package northpole.model.character;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;

/**
 * @author Yasmine Djebir, Adam Mankai
 */

public class PostmanElfTest {
    private PostmanElf postman;

    @BeforeEach
    void setUp(){
        postman = new PostmanElf("Larig", 'F', 17); // Default Christmas magic is 50
    }

    @Test
    void workIncreasesMagic() {
        postman.work();
        assertEquals(55, postman.getChristmasMagicMetric());
    }

    @Test
    void makesASound() {
        assertEquals(postman.makeASound(), "Bonjour!  Courrier !");
    }

}
