package network;

import java.net.URI;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;

import game.Deck;
import game.Tile;

/**
 * Superviseur basique simulant le comportement maître d'un arbitre réseau. 
 * Il distribue les tuiles, impose la première pose et surveille la pioche.
 */
public class Supervisor extends WebSocketClient {

    private static final String ID = "jax";

    private final List<String> playerIds;
    private final Deck deck;
    private int currentPlayerIndex = 0;
    private String pendingTile = null;
    private boolean started = false;
    private boolean waitingReferee = false;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private ScheduledFuture<?> advanceTask = null;
 

    /**
     * Initialise le superviseur réseau avec la liste des joueurs prévus.
     *
     * @param uri l'adresse web socket cible
     * @param playerIds la liste des identifiants des joueurs
     * @throws Exception en cas d'erreur réseau
     */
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

    public void onMessage(String raw) {
    Message msg = Message.parse(raw);
    if (msg == null) return;

    switch (msg.getKeyword()) {
        case "PLACES":
            if (msg.getSource().equals(ID) && pendingTile == null) {
                offerNextTile();
                return;
            }
            handlePlaces(msg);
            break;
        case "BLAMES": handleBlames(msg); break;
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

    /**
     * Traite les placements validés et passe au joueur suivant. 
     * Provoque la fermeture de la session si la pioche est vide.
     *
     * @param msg le message détaillant le placement
     */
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

    /**
     * Répète l'offre au joueur actif en cas de sanction/blâme pour l'obliger à rejouer.
     *
     * @param msg le message de blâme
     */
    private void handleBlames(Message msg) {
        // referee a rejeté → annuler l'avance du tour
        if (advanceTask != null) {
            advanceTask.cancel(false);
            advanceTask = null;
        }
        waitingReferee = false;
 
        // re-offrir la même tuile au même joueur
        if (pendingTile != null) {
            System.out.println("[supervisor] Placement rejeté, re-offre : " + pendingTile);
            send(ID + " OFFERS " + pendingTile + " " + currentPlayer());
        }
    }

    /**
     * Extrait la prochaine tuile de la pioche et l'offre au joueur courant
     * via une requête réseau "OFFERS".
     */
    private void offerNextTile() {
        Tile tile = deck.draw();
        if (tile == null) {
            send(ID + " CLOSES");
            return;
        }
        pendingTile = tile.getCode();
        send(ID + " OFFERS " + pendingTile + " " + currentPlayer());
    }

    /**
     * Récupère l'identifiant du joueur dont c'est actuellement le tour de jeu.
     *
     * @return le pseudo du joueur
     */
    private String currentPlayer() {
        return playerIds.get(currentPlayerIndex);
    }

    /**
     * Passe la main au joueur suivant dans la boucle de jeu.
     */
    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % playerIds.size();
    }
    }