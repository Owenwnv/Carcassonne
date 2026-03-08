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

    public boolean play(Tile tile, int x, int y) {
        if (board.canPlace(tile, x, y) && board.checkNeighbors(tile, x, y)) {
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