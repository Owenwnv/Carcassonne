package game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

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

    @Test
    void testHasAbbaye() {
        Tile tileWithAbbaye = new Tile("f-f-f-f:A");
        assertTrue(tileWithAbbaye.hasAbbaye(), "Doit détecter l'abbaye avec le suffixe :A");

        Tile tileWithoutAbbaye = new Tile("c-f-c-f");
        assertFalse(tileWithoutAbbaye.hasAbbaye(), "Ne doit pas détecter d'abbaye s'il n'y a pas le suffixe");
    }

    @Test
    void testCompatibleSides() {
        Tile tile = new Tile("c-f-c-f");
        
        assertTrue(tile.compatibleSides("c", "c"));
        
        assertTrue(tile.compatibleSides("c", "C"), "Une ville simple (c) doit être compatible avec une ville blason (C)");
        
        assertFalse(tile.compatibleSides("c", "r"), "Une ville (c) n'est pas compatible avec une route (r)");
        
        assertTrue(tile.compatibleSides("c1", "c2"), "Les segments numérotés d'un même terrain doivent être compatibles");
    }

    @Test
    void testTileMeepleManagement() {
        Tile tile = new Tile("c-f-c-f");
        
        assertFalse(tile.hasMeeple(), "La tuile ne doit pas avoir de meeple au départ");
        
        assertTrue(tile.placeMeeple("Owen", 1), "Le placement du meeple doit réussir");
        assertTrue(tile.hasMeeple());
        assertEquals("Owen", tile.getMeepleOwner());
        assertEquals(1, tile.getMeepleZone());
        
        assertFalse(tile.placeMeeple("Wassim", 2), "Ne doit pas pouvoir placer un deuxième meeple sur la même tuile");
    }
}
