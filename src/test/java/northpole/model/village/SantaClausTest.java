package northpole.model.village;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;

class SantaClausTest {

    @Test
    void getInstanceAlwaysReturnsTheSameObject() {
        SantaClaus first = SantaClaus.getInstance();
        SantaClaus second = SantaClaus.getInstance();

        assertSame(first, second);
    }
}