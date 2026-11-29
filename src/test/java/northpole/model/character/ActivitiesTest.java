package northpole.model.character;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ActivitiesTest {

    @Test
    void elfEntertainIncreasesMagic() {
        Elf elf = new Elf("Legolas", 'M', 3000);
        elf.entertain();
        assertEquals(55, elf.getChristmasMagicMetric());
    }

    @Test
    void elfWorkIncreasesMagic() {
        Elf elf = new Elf("Legolas", 'M', 3000);
        elf.work();
        assertEquals(55, elf.getChristmasMagicMetric());
    }

    @Test
    void elfBehaveFantasticallyIncreasesMagic() {
        Elf elf = new Elf("Legolas", 'M', 3000);
        elf.behaveFantastically();
        assertEquals(70, elf.getChristmasMagicMetric());
    }

    @Test
    void postmanElfWorkIncreasesMagic() {
        PostmanElf postman = new PostmanElf("Dobby", 'M', 40);
        postman.work();
        assertEquals(55, postman.getChristmasMagicMetric());
    }

    @Test
    void ChristmasFairyWorkIncreasesMagic() {
        ChristmasFairy fairy= new ChristmasFairy("Clochette", 'F', 40);
        fairy.work();
        assertEquals(55, fairy.getChristmasMagicMetric());
    }

    @Test
    void ChristmasFairyBehaveFantasticallyIncreasesMagic() {
        ChristmasFairy fairy= new ChristmasFairy("Clochette", 'F', 40);
        fairy.behaveFantastically();
        assertEquals(70, fairy.getChristmasMagicMetric());
    }

    @Test
    void werewolfBehaveFantasticallyIncreasesMagic() {
        Werewolf wolf = new Werewolf("Robert Pattinson", 'M', 40);
        wolf.behaveFantastically();
        assertEquals(70, wolf.getChristmasMagicMetric());
    }

    @Test
    void livingSnowmanBehaveFantasticallyIncreasesMagic() {
        LivingSnowman snowman = new LivingSnowman("Olaf", 'M', 3);
        snowman.behaveFantastically();
        assertEquals(70, snowman.getChristmasMagicMetric());
    }

    @Test
    void northSpiritBehaveFantasticallyIncreasesMagic() {
        NorthSpirit spirit = new NorthSpirit("Jack Frost", 'M', 300);
        spirit.behaveFantastically();
        assertEquals(70, spirit.getChristmasMagicMetric());
    }


}
