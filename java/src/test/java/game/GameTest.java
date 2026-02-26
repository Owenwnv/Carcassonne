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
}
