package game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    @Test
    void testNextTurnLoop() {
        Game game = new Game();
        Player p1 = new Player("Owen");
        Player p2 = new Player("Zakaria");
        
        game.addPlayer(p1);
        game.addPlayer(p2);
        
        assertEquals("Owen", game.getCurrentPlayer().getName());
        
        game.nextTurn();
        assertEquals("Zakaria", game.getCurrentPlayer().getName(), "Le tour doit passer à Zakaria");
        
        game.nextTurn();
        assertEquals("Owen", game.getCurrentPlayer().getName(), "Le tour doit boucler et revenir à Owen");
    }
    @Test
    void testPlayMove() {
        Game game = new Game();
        Tile t = new Tile("c-c-c-c");
        
        assertTrue(game.play(t, 0, 0, false, -1));
        assertFalse(game.play(t, 0, 0, false, -1));
    }

    @Test
    void testGameIsOverWhenDeckIsEmpty() {
        Game game = new Game();
        
        assertFalse(game.isOver(), "Le jeu ne doit pas être terminé au début");
    }

    @Test
    void testStartGamePlacesFirstTile() {
        Game game = new Game();
        game.startGame();
        assertNotNull(game.getBoard().getTile(0, 0), "La méthode startGame doit placer une tuile en (0,0)");
    }

    @Test
    void testDrawTileForCurrentPlayer() {
        Game game = new Game();
        game.addPlayer(new Player("Wassim"));
        Tile drawn = game.drawTileForCurrentPlayer();
        assertNotNull(drawn);
        assertEquals(drawn, game.getCurrentPlayer().getDrawnTile());
    }

    @Test
    void testPlayWithMeeplePlacement() {
        Game game = new Game();
        Player p1 = new Player("Zakaria");
        game.addPlayer(p1);
        Tile t = new Tile("c-f-c-f");
        boolean success = game.play(t, 0, 0, true, 1);
        assertTrue(success);
        assertEquals(6, p1.getMeeples());
        assertEquals("Zakaria", game.getBoard().getTile(0, 0).getMeepleOwner());
    }
}
