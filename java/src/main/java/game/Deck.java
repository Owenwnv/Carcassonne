package game;

import java.util.ArrayList;
import java.util.List;

public class Deck {

    private List<Tile> tiles;

    public Deck() {
        tiles = new ArrayList<>();

        tiles.add(new Tile("c-f-c-f"));
        tiles.add(new Tile("f-f-f-f"));
        tiles.add(new Tile("r-f-r-f"));
    }

    public Tile draw() {
        if (tiles.isEmpty())
            return null;

        return tiles.remove(0);
    }
}