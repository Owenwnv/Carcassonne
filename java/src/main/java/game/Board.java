package src.main.java.game;

import java.util.HashMap;
import java.util.Map;

import src.main.java.game.util.Position;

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

    public boolean checkNeighbors(Tile tile, int x, int y) {

        Tile north = getTile(x, y - 1);
        if (north != null) {
            if (!tile.getNorth().equals(north.getSouth()))
                return false;
        }

        Tile south = getTile(x, y + 1);
        if (south != null) {
            if (!tile.getSouth().equals(south.getNorth()))
                return false;
        }

        Tile east = getTile(x + 1, y);
        if (east != null) {
            if (!tile.getEast().equals(east.getWest()))
                return false;
        }

        Tile west = getTile(x - 1, y);
        if (west != null) {
            if (!tile.getWest().equals(west.getEast()))
                return false;
        }

        return true;
    }
}
