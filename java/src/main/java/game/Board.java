package game;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import game.util.Direction;
import game.util.Position;

public class Board {

    private Map<Position, Tile> tiles;

    public Board() {
        this.tiles = new HashMap<>();
    }

    public boolean canPlace(Tile tile, int x, int y) {
        return !tiles.containsKey(new Position(x, y));
    }

    public void place(Tile tile, int x, int y) {
        tiles.put(new Position(x, y), tile);
    }

    public Tile getTile(int x, int y) {
        return tiles.get(new Position(x, y));
    }

    public boolean checkNeighbors(Tile tile, int x, int y) {
        if (tiles.containsKey(new Position(x, y))) return false;
        return hasValidNeighbors(tile, x, y);
    }

    private boolean hasValidNeighbors(Tile tile, int x, int y) {
        boolean hasNeighbor = false;
        for (Direction dir : Direction.values()) {
            Tile neighbor = tiles.get(dir.offset(x, y));
            if (neighbor != null) {
                hasNeighbor = true;
                if (!compatibleWithNeighbor(tile, neighbor, dir)) return false;
            }
        }
        return tiles.isEmpty() || hasNeighbor;
    }

    private boolean compatibleWithNeighbor(Tile tile, Tile neighbor, Direction dir) {
        assert dir.opposite() != null;
        return tile.compatibleSides(
                tile.getSegmentsOnSide(dir),
                neighbor.getSegmentsOnSide(dir.opposite())
        );
    }

    public String exportToJson() {
        StringBuilder sb = new StringBuilder("[\n");
        int count = 0;
        for (Map.Entry<Position, Tile> entry : tiles.entrySet()) {
            Position p = entry.getKey();
            Tile t = entry.getValue();
            sb.append("  { \"x\": ").append(p.getX())
                    .append(", \"y\": ").append(p.getY())
                    .append(", \"code\": \"").append(t.getCode()).append("\" }");
            if (++count < tiles.size()) sb.append(",");
            sb.append("\n");
        }
        sb.append("]");
        return sb.toString();
    }
}