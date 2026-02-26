package game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void testPlaceAndGet() {
        Tile t = new Tile("c-c-c-c");
        assertTrue(board.canPlace(t, 0, 0));
        
        board.place(t, 0, 0);
        
        assertFalse(board.canPlace(t, 0, 0), "La case (0,0) est déjà occupée");
        assertEquals(t, board.getTile(0, 0));
    }

    @Test
    void testCheckNeighborsCompatibility() {
        Tile center = new Tile("r-f-r-f");
        board.place(center, 0, 0);

        Tile northValid = new Tile("f-f-r-f");
        assertTrue(board.checkNeighbors(northValid, 0, -1), "Devrait accepter la connexion Route-Route");

        Tile northInvalid = new Tile("f-f-f-f");
        assertFalse(board.checkNeighbors(northInvalid, 0, -1), "Devrait refuser la connexion Route-Champ");
    }

    @Test
    void testScenarioRotation() {
        Tile center = new Tile("f-f-f-f");
        board.place(center, 0, 0);

        Tile road = new Tile("f-r-f-r");
        assertFalse(board.checkNeighbors(road, 1, 0));

        road.rotateRight(); 
        assertTrue(board.checkNeighbors(road, 1, 0));
        board.place(road, 1, 0);
    }

    @Test
    void testDisconnectedPlacementRefused() {
        board.place(new Tile("c-f-c-f"), 0, 0);

        Tile disconnected = new Tile("r-r-r-r");
        assertFalse(board.checkNeighbors(disconnected, 5, 5), "Une tuile sans voisin doit être refusée");
    }

    @Test
    void testAbbayeParsingAndCompatibility() {
        Tile center = new Tile("f-f-f-f:A");
        board.place(center, 0, 0);
        
        Tile westTile = new Tile("r-f-r-f");
        assertTrue(board.checkNeighbors(westTile, -1, 0), "Doit ignorer le :A lors de la vérification des bords");
    }

    @Test
    void testMultipleNeighborsCompatibility() {
        Tile westTile = new Tile("f-r-f-f"); 
        board.place(westTile, 0, 0);

        Tile eastTile = new Tile("f-f-f-r");
        board.place(eastTile, 2, 0);
        
        Tile validMiddleTile = new Tile("c-r-c-r");
        assertTrue(board.checkNeighbors(validMiddleTile, 1, 0), "Doit accepter une tuile compatible des deux côtés");

        Tile invalidMiddleTile = new Tile("c-f-c-r");
        assertFalse(board.checkNeighbors(invalidMiddleTile, 1, 0), "Doit refuser si au moins UN des voisins est incompatible");
    }
}