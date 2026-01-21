package game;

import game.util.Position;
import java.util.HashMap;
import java.util.Map;

public class Board {

    private Map<Position, Tile> tiles;

    public Board() {
        this.tiles = new HashMap<>();
    }

    public boolean canPlace(Tile tile, int x, int y) {
        Position pos = new Position(x, y);
        return !tiles.containsKey(pos);
    }

    public void place(Tile tile, int x, int y) {
        Position pos = new Position(x, y);
        tiles.put(pos, tile);
    }

    public Tile getTile(int x, int y) {
        return tiles.get(new Position(x, y));
    }

}
