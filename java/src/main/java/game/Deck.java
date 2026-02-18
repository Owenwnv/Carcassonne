package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {

    private List<Tile> tiles;

    public Deck() {
        tiles = new ArrayList<>();
        initTiles();
        Collections.shuffle(tiles);
    }

    private void initTiles() {
        addTiles("f-f-f-f:A", 2);

        addTiles("f-f-r-f:A", 4);

        addTiles("C-C-C-C", 1);

        addTiles("c-r-f-r", 4);

        addTiles("c-f-f-f", 5);

        addTiles("f-C-f-C", 2);

        addTiles("c-f-c-f", 1);

        addTiles("f-c-f-c", 3);

        addTiles("c-c-f-f", 2);

        addTiles("c-r-r-f", 3);

        addTiles("c-f-r-r", 3);

        addTiles("c-r-r-r", 3);

        addTiles("C-f-f-C", 2);

        addTiles("c-f-f-c", 3);

        addTiles("C-r-r-C", 2);

        addTiles("c-r-r-c", 3);

        addTiles("C-C-f-C", 1);

        addTiles("c-c-f-c", 3);

        addTiles("C-C-r-C", 2);

        addTiles("c-c-r-c", 1);

        addTiles("r-f-r-f", 8);

        addTiles("f-f-r-r", 9);

        addTiles("r-r-r-r", 4);

        addTiles("r-r-r-r", 1);
    }


    private void addTiles(String code, int count) {
        for (int i = 0; i < count; i++) {
            tiles.add(new Tile(code));
        }
    }

    public Tile draw() {
        if (tiles.isEmpty())
            return null;

        return tiles.remove(0);
    }

    public Boolean isEmpty(){
        return tiles.isEmpty();
    }
}