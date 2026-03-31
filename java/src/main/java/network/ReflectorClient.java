package network;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import game.Board;
import game.Tile;

/**
 * Client de connexion se greffant au serveur réflecteur officiel. 
 * Il agit comme un robot (Bot) autonome qui interprète les messages 
 * et joue intelligemment sur le réseau.
 */
public class ReflectorClient extends WebSocketClient {    
    private final String playerId;
    private final Board board = new Board();
    private boolean gameOver = false;
    private final BoardServer boardServer;
    private final Map<String, Integer> scores = new HashMap<>();

    /**
     * Construit et connecte le client au Réflecteur cible.
     *
     * @param uri l'adresse web socket cible
     * @param playerId le nom du bot sur le réseau
     * @param withBoardServer déclenche le serveur de synchronisation avec React si true
     * @throws Exception si la connexion échoue
     */
    public ReflectorClient(String uri, String playerId, boolean withBoardServer) throws Exception {
        super(new URI(uri));
        this.playerId = playerId;
        this.boardServer = withBoardServer ? new BoardServer(4000) : null;
    }

    @Override
    public void onOpen(ServerHandshake handshake) {
        System.out.println("[" + playerId + "] connecté");
        if (boardServer != null) boardServer.start();
        send(playerId + " ENTERS");
    }

    /**
     * Vérifie si la partie sur le serveur est clôturée.
     *
     * @return true si la session est terminée
     */
    public boolean isGameOver() { return gameOver; }
    
    /**
     * Récupère le tableau des scores actualisé en direct par le réseau.
     *
     * @return une Map liant les identifiants aux points obtenus
     */
    public Map<String, Integer> getScores() { return scores; }

    @Override
    public void onMessage(String raw) {
        Message msg = Message.parse(raw);
        if (msg == null) return;
        switch (msg.getKeyword()) {
            case "OFFERS": handleOffers(msg); break;
            case "PLACES": handlePlaces(msg); break;
            case "BLAMES": handleBlames(msg); break;
            case "SCORES": handleScores(msg); break;
            case "ELECTS": handleElects(msg); break;
            case "LEAVES": handleLeaves(msg); break;
            case "CLOSES": gameOver = true; break;
            default: System.out.println("[ignored] " + msg);
        }
    }

    @Override
    public void onClose(int code, String reason, boolean remote) {
        System.out.println("[" + playerId + "] déconnecté : " + reason);
    }

    @Override
    public void onError(Exception e) {
        System.err.println("[" + playerId + "] erreur : " + e.getMessage());
    }

    /**
     * Écoute les attributions de tuiles. Si le serveur désigne ce Bot,
     * l'algorithme cherche de manière autonome le premier emplacement valide
     * et envoie sa requête de placement.
     *
     * @param msg le message contenant l'offre réseau
     */
    private void handleOffers(Message msg) {
    String tuileCode = msg.getParam(0);
    String joueur = msg.getParam(1);
    if (!playerId.equals(joueur)) return;

    try { Thread.sleep(2000); } catch (InterruptedException e) {}

    boolean played = false;
    search:
    for (int x = -10; x <= 10; x++) {
        for (int y = -10; y <= 10; y++) {
            Tile tile = new Tile(tuileCode);
            for (int rot = 0; rot < 4; rot++) {
                if (board.canPlace(tile, x, y) && board.checkNeighbors(tile, x, y)) {
                    sendPlace(tile.getCode(), x, y, "none");
                    played = true;
                    break search;
                }
                tile.rotateRight();
            }
        }
    }
    if (!played) System.out.println("[BOT " + playerId + "] Impossible de jouer " + tuileCode);
}

    /**
     * Gère la validation d'un coup effectuée par l'arbitre.
     * Met à jour le plateau virtuel local et transfère immédiatement 
     * le nouveau JSON à l'application web.
     *
     * @param msg le message validant le placement
     */
    private void handlePlaces(Message msg) {
        String source = msg.getSource();
        String tileCode = msg.getParam(0);
        String coordStr = msg.getParam(1);
        if (coordStr == null || !coordStr.contains(":")) return;
        String[] coords = coordStr.split(":");
        int x = Integer.parseInt(coords[0]);
        int y = Integer.parseInt(coords[1]);
        board.place(new Tile(tileCode), x, y);
        System.out.println(">>> " + source + " a posé " + tileCode + " en " + x + ":" + y);
        if (boardServer != null) {
            String json = board.exportToJson();
            boardServer.lastBoardJson = json;
            boardServer.broadcast(json);
        }
    }

    /**
     * Traite un avis de sanction (blâme) envoyé par l'arbitre.
     *
     * @param msg le message de blâme
     */
    private void handleBlames(Message msg) {
        System.out.println("[BLAMES] rang=" + msg.getParam(0) + " raison=" + msg.getParam(1));
    }

    /**
     * Récolte et met à jour les attributions de points de victoire
     * diffusées sur le réflecteur.
     *
     * @param msg le message contenant les scores
     */
    private void handleScores(Message msg) {
        String pid = msg.getParam(0);
        int pts = Integer.parseInt(msg.getParam(1));
        scores.merge(pid, pts, Integer::sum);
        System.out.println("[SCORES] " + pid + " gagne " + pts + " pts");
    }

    /**
     * Signale les attributions de rôle en début de partie.
     *
     * @param msg le message désignant les rôles
     */
    private void handleElects(Message msg) {
        System.out.println("[ELECTS] " + msg.getParam(0) + " est " + msg.getParam(1));
    }

    /**
     * Traite l'information de départ réseau d'un participant.
     *
     * @param msg le message de départ
     */
    private void handleLeaves(Message msg) {
        System.out.println("[LEAVES] " + msg.getSource() + " quitte");
    }

    /**
     * Construit et expédie une requête réseau pour forcer le placement 
     * physique d'une tuile et potentiellement d'un pion sur le réflecteur.
     *
     * @param tile le code complet de la tuile rotatée
     * @param x la coordonnée X visée
     * @param y la coordonnée Y visée
     * @param meeple l'identifiant de la zone du meeple (ou "none")
     */
    public void sendPlace(String tile, int x, int y, String meeple) {
        send(playerId + " PLACES " + tile + " " + x + ":" + y + " " + meeple);
    }

    /**
     * Déconnecte proprement le client du réflecteur en annonçant son départ.
     */
    public void leave() {
        if (isOpen()) send(playerId + " LEAVES");
    }
}