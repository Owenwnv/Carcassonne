package game;

public class TestBoard {

    public static void main(String[] args) {

        Board board = new Board();

        Tile t1 = new Tile("c-f-c-f");
        Tile t2 = new Tile("f-r-f-r");

        board.place(t1,0,0);
        board.place(t2,1,0);

        board.printGridBoard(2);
    }
}