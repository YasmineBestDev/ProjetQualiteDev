package northpole.model.character;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author Yasmine Djebir, Adam Mankai
 */

class ElfTest {
    private Elf elf;

    @BeforeEach
    void setUp(){
        elf = new Elf("Maroon", 'M', 14); // Default Christmas magic is 50
    }

    @Test
    void entertainIncreasesMagic() {
        elf.entertain();
        assertEquals(55, elf.getChristmasMagicMetric());
    }

    @Test
    void workIncreasesMagic() {
        elf.work();
        assertEquals(55, elf.getChristmasMagicMetric());
    }

    @Test
    void behaveFantasticallyIncreasesMagic() {
        elf.behaveFantastically();
        assertEquals(70, elf.getChristmasMagicMetric());
    }

    @Test
    void makesASound() {
        assertEquals(elf.makeASound(), "Hihihi !");
    }

}