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
}