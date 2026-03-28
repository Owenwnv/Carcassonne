package network;

import java.net.URI;
import java.util.List;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import game.Deck;
import game.Tile;

public class Supervisor extends WebSocketClient {

    private static final String ID = "jax";

    private final List<String> playerIds;
    private final Deck deck;
    private int currentPlayerIndex = 0;
    private String pendingTile = null;

    public Supervisor(String uri, List<String> playerIds) throws Exception {
        super(new URI(uri));
        this.playerIds = playerIds;
        this.deck = new Deck();
    }

    @Override
    public void onOpen(ServerHandshake handshake) {
        send(ID + " ENTERS");

        for (String pid : playerIds) {
            send(ID + " ELECTS " + pid + " player");
        }
        send(ID + " ELECTS referee referee");

        Tile startTile = deck.draw();
        send(ID + " PLACES " + startTile.getCode() + " 0:0 none");

        offerNextTile();
    }

    @Override
    public void onMessage(String raw) {
        Message msg = Message.parse(raw);
        if (msg == null) return;

        switch (msg.getKeyword()) {
            case "PLACES" -> handlePlaces(msg);
            case "BLAMES" -> handleBlames(msg);
        }
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("[supervisor] Déconnecté : " + reason);
    }