package game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    @Test
    void testInitialState() {
        Player player = new Player("Owen");
        
        assertEquals("Owen", player.getName(), "Le nom du joueur doit être correct");
        assertEquals(7, player.getMeeples(), "Un joueur doit commencer avec 7 meeples");
        assertEquals(0, player.getScore(), "Le score initial doit être 0");
        assertTrue(player.hasMeeple(), "Le joueur devrait avoir des meeples au début");
    }

    @Test
    void testMeeplePlacementAndReturn() {
        Player player = new Player("Abderazak");
        
        player.placeMeeple();
        assertEquals(6, player.getMeeples(), "Le nombre de meeples doit diminuer après un placement");
        
        for (int i = 0; i < 6; i++) {
            player.placeMeeple();
        }
        
        assertEquals(0, player.getMeeples());
        assertFalse(player.hasMeeple(), "Le joueur ne devrait plus avoir de meeples");
        
        player.returnMeeple();
        assertEquals(1, player.getMeeples(), "Le joueur devrait avoir récupéré 1 meeple");
        assertTrue(player.hasMeeple());
    }

    @Test
    void testAddScore() {
        Player player = new Player("Owen");
        player.addScore(5);
        assertEquals(5, player.getScore());
        
        player.addScore(9);
        assertEquals(14, player.getScore(), "Le score doit s'additionner correctement");
    }

    @Test
    void testDrawnTileStorage() {
        Player player = new Player("Abderazak");
        assertNull(player.getDrawnTile(), "aucune tuile au départ");
        
        Tile t = new Tile("r-r-r-r");
        player.setDrawnTile(t);
        
        assertEquals(t, player.getDrawnTile(), "la tuile piochée doit être mémorisée");
    }
}