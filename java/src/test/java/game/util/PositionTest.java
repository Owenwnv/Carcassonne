package game.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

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

    @Test
    void testGettersAndSetters() {
        Position p = new Position(5, -3);
        assertEquals(5, p.getX());
        assertEquals(-3, p.getY());
        p.setPosition(10, 20);
        assertEquals(10, p.getX());
        assertEquals(20, p.getY());
    }

    @Test
    void testToString() {
        Position p = new Position(7, 8);
        assertEquals("(7,8)", p.toString());
    }
}