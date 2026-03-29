package network;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;

class MessageTest {

    @Test
    void testParseValidPlacesMessage() {
        Message msg = Message.parse("player1 PLACES c-f-c-f 0:0 none");
        
        assertNotNull(msg, "Le message doit être décodé");
        assertEquals("player1", msg.getSource());
        assertEquals("PLACES", msg.getKeyword());
        assertEquals("c-f-c-f", msg.getParam(0));
        assertEquals("0:0", msg.getParam(1));
    }

    @Test
    void testParseInvalidMessage() {
        assertNull(Message.parse("mot_seul"));
        assertNull(Message.parse(""));
    }
}