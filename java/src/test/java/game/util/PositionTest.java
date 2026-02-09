package src.test.java.game.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PositionTest {

    @Test
    void testEqualsAndHashCode() {
        Position p1 = new Position(1, 2);
        Position p2 = new Position(1, 2);
        Position p3 = new Position(3, 4);

        assertEquals(p1, p2, "Deux positions identiques devraient être égales");
        assertEquals(p1.hashCode(), p2.hashCode(), "Leurs hashCodes devraient être identiques");
        
        assertNotEquals(p1, p3);
    }
}