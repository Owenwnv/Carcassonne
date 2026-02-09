package src.test.java.game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TileTest {

    @Test
    void testGetSides() {
        Tile tile = new Tile("c-r-f-s");
        
        assertEquals("c", tile.getNorth());
        assertEquals("r", tile.getEast());
        assertEquals("f", tile.getSouth());
        assertEquals("s", tile.getWest());
    }

    @Test
    void testRotateRight() {
        Tile tile = new Tile("c-r-f-s");

        tile.rotateRight();

        assertEquals("s", tile.getNorth(), "L'ancien Ouest doit devenir le Nord");
        assertEquals("c", tile.getEast());
        assertEquals("r", tile.getSouth());
        assertEquals("f", tile.getWest());
        assertEquals("s-c-r-f", tile.getCode());
    }

    @Test
    void testIsBlason() {
        Tile tile = new Tile("C"); 
        assertTrue(tile.isBlason(), "Doit détecter un blason");
        
        Tile tileNo = new Tile("c-f-c-f");
        assertFalse(tileNo.isBlason());
    }
}
