package network;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;
import java.net.InetSocketAddress;

public class BoardServer extends WebSocketServer {
    public  String lastBoardJson = "[]";
    public BoardServer(int port) {
        super(new InetSocketAddress(port));
    }

    @Override
    public void onOpen(WebSocket conn, ClientHandshake handshake) {
        System.out.println("[BoardServer] React connecté");
        conn.send(lastBoardJson); // envoie l'état actuel immédiatement
    }
    @Override
    public void onClose(WebSocket conn, int code, String reason, boolean remote) {
        System.out.println("[BoardServer] React déconnecté");
    }

    @Override
    public void onMessage(WebSocket conn, String message) {}

    @Override
    public void onError(WebSocket conn, Exception e) {
        System.err.println("[BoardServer] erreur : " + e.getMessage());
    }

    @Override
    public void onStart() {
        System.out.println("[BoardServer] démarré sur port " + getPort());
    }

}