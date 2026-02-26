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
        
        assertTrue(game.play(t, 0, 0), "Le placement de la première tuile doit réussir");
        
        assertFalse(game.play(t, 0, 0), "On ne doit pas pouvoir jouer sur une case occupée via le Game");
    }

    @Test
    void testGameIsOverWhenDeckIsEmpty() {
        Game game = new Game();
        
        assertFalse(game.isOver(), "Le jeu ne doit pas être terminé au début");
    }
}
