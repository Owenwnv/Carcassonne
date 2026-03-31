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
            case "PLACES" : handlePlaces(msg); break;
            case "BLAMES" : handleBlames(msg); break;
        }
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("[supervisor] Déconnecté : " + reason);
    }
    @Override
    public void onError(Exception e) {
        System.err.println("[supervisor] Erreur : " + e.getMessage());
    }

    private void handlePlaces(Message msg) {
        if (!msg.getSource().equals(currentPlayer())) return;

        pendingTile = null;
        nextPlayer();

        if (deck.isEmpty()) {
            send(ID + " CLOSES");
        } else {
            offerNextTile();
        }
    }

    private void handleBlames(Message msg) {
        if (pendingTile != null) {
            send(ID + " OFFERS " + pendingTile + " " + currentPlayer());
        }
    }

    private void offerNextTile() {
        Tile tile = deck.draw();
        if (tile == null) {
            send(ID + " CLOSES");
            return;
        }
        pendingTile = tile.getCode();
        send(ID + " OFFERS " + pendingTile + " " + currentPlayer());
    }

    private String currentPlayer() {
        return playerIds.get(currentPlayerIndex);
    }

    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % playerIds.size();
    }
    }