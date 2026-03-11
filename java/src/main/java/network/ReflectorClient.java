package network;
import java.net.URI;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

public class ReflectorClient extends WebSocketClient {    
    private final String playerId;


    public ReflectorClient(String uri, String playerId) throws Exception {
        super(new URI(uri));
        this.playerId = playerId;
    }
    @Override
    public void onOpen(ServerHandshake handshake) {
        System.out.println(" connecté");
        send(playerId + " ENTERS");
    }
}
