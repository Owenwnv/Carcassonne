package network;

import java.net.InetSocketAddress;

import org.java_websocket.WebSocket;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.server.WebSocketServer;

/**
 * Serveur WebSocket tournant localement chargé d'envoyer l'état 
 * du plateau en direct à l'application web React.
 */
public class BoardServer extends WebSocketServer {
    public  String lastBoardJson = "[]";
    
    /**
     * Démarre le serveur local sur un port précis.
     *
     * @param port le numéro du port d'écoute
     */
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