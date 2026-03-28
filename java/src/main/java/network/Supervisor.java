package network;

import java.net.URI;
import java.util.List;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import game.Deck;
import game.Tile;

public class Supervisor extends WebSocketClient {

    private static final String ID = "supervisor";

    private final List<String> playerIds;
    private final Deck deck;
    private int currentPlayerIndex = 0;
    private String pendingTile = null;

    public Supervisor(String uri, List<String> playerIds) throws Exception {
        super(new URI(uri));
        this.playerIds = playerIds;
        this.deck = new Deck();
    }
