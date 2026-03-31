package game;
import java.util.ArrayList;
import java.util.List;

/**
 * Supervise et coordonne le déroulement d'une partie locale en reliant 
 * le plateau, les joueurs et la pioche.
 */
public class Game {

    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;
    private Deck deck;

    /**
     * Initialise une nouvelle instance de jeu avec un plateau, 
     * une pioche pleine et une liste vide de joueurs.
     */
    public Game() {
        this.board = new Board();
        this.players = new ArrayList<>();
        this.deck = new Deck();
    }

    /**
     * Démarre la partie en plaçant obligatoirement la toute première 
     * tuile piochée au centre absolu du plateau (0,0).
     */
    public void startGame() {
        if (!deck.isEmpty()) {
            Tile startTile = deck.draw();
            board.place(startTile, 0, 0);
            currentPlayerIndex = 0;
        }
    }

    /**
     * Pioche une tuile et l'assigne directement au joueur actif.
     *
     * @return la tuile piochée, ou null si la pioche est vide
     */
    public Tile drawTileForCurrentPlayer() {
        if (deck.isEmpty() || players.isEmpty()) {
            return null;
        }
        Tile drawn = deck.draw();
        getCurrentPlayer().setDrawnTile(drawn);
        return drawn;
    }

    /**
     * Tente de jouer un coup complet en posant une tuile et potentiellement un meeple.
     *
     * @param tile la tuile à poser
     * @param x la coordonnée X visée
     * @param y la coordonnée Y visée
     * @param wantToPlaceMeeple indique si le joueur souhaite engager un pion
     * @param zoneIndex l'index de la zone de la tuile ciblée par le meeple
     * @return true si l'action complète a réussi, false si le coup est illégal
     */
    public boolean play(Tile tile, int x, int y, boolean wantToPlaceMeeple, int zoneIndex) {
        if (board.canPlace(tile, x, y) && board.checkNeighbors(tile, x, y)) {
            if (wantToPlaceMeeple) {
                Player currentPlayer = getCurrentPlayer();
                if (currentPlayer.hasMeeple()) {
                    currentPlayer.placeMeeple();
                    tile.placeMeeple(currentPlayer.getName(), zoneIndex);
                } else {
                    return false;
                }
            }
            board.place(tile, x, y);
            return true;
        }
        return false;
    }

    /**
     * Récupère le plateau actuel du jeu.
     *
     * @return le Board de la partie
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Récupère le joueur dont c'est actuellement le tour de jouer.
     *
     * @return le joueur actif
     */
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    /**
     * Valide la fin du tour actuel et donne la main au joueur suivant.
     */
    public void nextTurn() {
        currentPlayerIndex++;
        if(currentPlayerIndex>=players.size()){
            currentPlayerIndex=0;
        }
    }
    
    /**
     * Ajoute un nouveau participant à la partie.
     *
     * @param player le joueur à rajouter
     */
    public void addPlayer(Player player) {
        players.add(player);
    }

    /**
     * Détermine si la partie est arrivée à son terme naturel.
     *
     * @return true si la pioche est vide, false sinon
     */
    public boolean isOver() {
        return deck.isEmpty();
    }
}