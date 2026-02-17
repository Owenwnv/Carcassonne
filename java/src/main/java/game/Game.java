package java.src.main.java.game;

public class Game {

    private Board board;

    public Game() {
        this.board = new Board();
    }

    public boolean play(Tile tile, int x, int y) {
        if (board.canPlace(tile, x, y)) {
            board.place(tile, x, y);
            return true;
        }
        return false;
    }

    public Board getBoard() {
        return board;
    }
}