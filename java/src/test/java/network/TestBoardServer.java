package network;

import org.java_websocket.WebSocket;
import org.junit.jupiter.api.*;
import java.net.URI;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import static org.junit.jupiter.api.Assertions.*;

class BoardServerTest {

    private BoardServer server;
    private int port;

    @BeforeEach
    void setUp() throws InterruptedException {
        server = new BoardServer(0);
        server.start();
        Thread.sleep(300);
        port = server.getPort();
    }

    @AfterEach
    void tearDown() throws Exception {
        server.stop();
    }

    @Test
    void testServerStarts() {
        assertNotNull(server);
        assertTrue(port > 0);
    }

}