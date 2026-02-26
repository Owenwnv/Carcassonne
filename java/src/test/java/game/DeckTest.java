package game;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DeckTest {

    @Test
    void testDeckContainsExactly72Tiles() {
        Deck deck = new Deck();
        int count = 0;
        
        while (deck.draw() != null) {
            count++;
        }
        
        assertEquals(72, count, "deck need to contain exactly 72 tiles");
    }

    @Test
    void testDrawReducesSize() {
        Deck deck = new Deck();
        Tile t1 = deck.draw();
        
        assertNotNull(t1, "first tile should not be null");
    }
}
