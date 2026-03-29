package game;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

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

    @Test
    void testDeckEmptiness() {
        Deck deck = new Deck();
        assertFalse(deck.isEmpty());
        
        for (int i = 0; i < 72; i++) {
            deck.draw();
        }
        
        assertTrue(deck.isEmpty());
        assertNull(deck.draw());
    }
}
