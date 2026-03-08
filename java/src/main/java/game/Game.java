package game;
import java.util.List;
import java.util.ArrayList;

public class Game {

    private Board board;
    private List<Player> players;
    private int currentPlayerIndex;
    private Deck deck;

    public Game() {
        this.board = new Board();
        this.players = new ArrayList<>();
        this.deck = new Deck();
    }

    public void startGame() {
        if (!deck.isEmpty()) {
            Tile startTile = deck.draw();
            board.place(startTile, 0, 0);
            currentPlayerIndex = 0;
        }
    }

    public Tile drawTileForCurrentPlayer() {
        if (deck.isEmpty() || players.isEmpty()) {
            return null;
        }
        Tile drawn = deck.draw();
        getCurrentPlayer().setDrawnTile(drawn);
        return drawn;
    }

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

    public Board getBoard() {
        return board;
    }

    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public void nextTurn() {
        currentPlayerIndex++;
        if(currentPlayerIndex>=players.size()){
            currentPlayerIndex=0;
        }
    }
    
    public void addPlayer(Player player) {
        players.add(player);
    }

    public boolean isOver() {
        return deck.isEmpty();
    }
    
}