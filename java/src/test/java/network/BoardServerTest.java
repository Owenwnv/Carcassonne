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

    @Test
    void testClientCanConnect() throws Exception {
        boolean[] connected = {false};

        WebSocketClient client = new WebSocketClient(new URI("ws://localhost:" + port)) {
            @Override public void onOpen(ServerHandshake h) { connected[0] = true; }
            @Override public void onMessage(String msg) {}
            @Override public void onClose(int code, String reason, boolean remote) {}
            @Override public void onError(Exception e) {}
        };

        client.connectBlocking();
        assertTrue(connected[0]);
        client.closeBlocking();
    }

    @Test
    void testClientCanSendMessage() throws Exception {
        boolean[] received = {false};

        BoardServer testServer = new BoardServer(0) {
            @Override
            public void onMessage(WebSocket conn, String message) {
                received[0] = "hello".equals(message);
            }
        };
        testServer.start();
        Thread.sleep(300);
        int testPort = testServer.getPort();

        WebSocketClient client = new WebSocketClient(new URI("ws://localhost:" + testPort)) {
            @Override public void onOpen(ServerHandshake h) { send("hello"); }
            @Override public void onMessage(String msg) {}
            @Override public void onClose(int code, String reason, boolean remote) {}
            @Override public void onError(Exception e) {}
        };

        client.connectBlocking();
        Thread.sleep(300);
        assertTrue(received[0]);
        client.closeBlocking();
        testServer.stop();
    }

}