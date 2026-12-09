package northpole.model.character;

import northpole.model.prank.Prank;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests of the prank behaviour of the elf.
 *
 * @author Adam Mankai
 */
class ElfStateTest {

    @Test
    void normalElfPlaysNoPrank() {
        Elf elf = new Elf("Buddy", 'M', 30);
        PostmanElf witness = new PostmanElf("Pat", 'M', 40);
        elf.playPrank(Prank.MAGIC_MILK, List.of(witness));
        assertEquals(50, witness.getChristmasMagicMetric());
    }

    @Test
    void pranksterElfIncreasesHumanoidMagic() {
        Elf elf = new Elf("Buddy", 'M', 30);
        PostmanElf witness = new PostmanElf("Pat", 'M', 40);
        elf.becomePrankster();
        elf.playPrank(Prank.MAGIC_MILK, List.of(witness));
        assertEquals(53, witness.getChristmasMagicMetric());
    }

    @Test
    void pranksterElfDecreasesCreatureMagic() {
        Elf elf = new Elf("Buddy", 'M', 30);
        Reindeer witness = new Reindeer("Rudolph", 'M', 8);
        elf.becomePrankster();
        elf.playPrank(Prank.MAGIC_MILK, List.of(witness));
        assertEquals(47, witness.getChristmasMagicMetric());
    }

    @Test
    void elfBecomingNormalPlaysNoPrank() {
        Elf elf = new Elf("Buddy", 'M', 30);
        PostmanElf witness = new PostmanElf("Pat", 'M', 40);
        elf.becomePrankster();
        elf.becomeNormal();
        elf.playPrank(Prank.MAGIC_MILK, List.of(witness));
        assertEquals(50, witness.getChristmasMagicMetric());
    }
}