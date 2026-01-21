package game;

public class Test {

    public static void main(String[] args) {

        Board board = new Board();

        Tile t1 = new Tile("c-f-c-f");
        Tile t2 = new Tile("f-f-f-f");

        System.out.println("Peut placer t1 en (0,0) ? " + board.canPlace(t1, 0, 0));
        board.place(t1, 0, 0);

        System.out.println("Peut placer t2 en (0,0) ? " + board.canPlace(t2, 0, 0));
        System.out.println("Peut placer t2 en (1,0) ? " + board.canPlace(t2, 1, 0));
        board.place(t2, 1, 0);

        System.out.println();
        System.out.println(board);
    }
}
