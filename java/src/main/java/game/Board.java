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
            Tile neighbor = tiles.get(getNeighborPosition(x, y, dir));
            if (neighbor != null) {
                hasNeighbor = true;
                if (!compatibleWithNeighbor(tile, neighbor, dir)) return false;
            }
        }
        return tiles.isEmpty() || hasNeighbor;
    }

    private boolean compatibleWithNeighbor(Tile tile, Tile neighbor, Direction dir) {
        return tile.compatibleSides(
                tile.getSegmentsOnSide(dir),
                neighbor.getSegmentsOnSide(dir.opposite())
        );
    }

    public void printBoard() {
        for (int y = -3; y <= 3; y++) {
            for (int x = -3; x <= 3; x++) {
                Tile t = getTile(x, y);
                if (t == null)
                    System.out.print("[     ]");
                else
                    System.out.print("[" + t.getCode() + "]");
            }
            System.out.println();
        }
    }
    
    private Position getNeighborPosition(int x, int y, Direction dir) {
        switch (dir) {
            case NORTH: return new Position(x, y - 1);
            case SOUTH: return new Position(x, y + 1);
            case EAST:  return new Position(x + 1, y);
            case WEST:  return new Position(x - 1, y);
            default: return new Position(x, y);
        }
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
            
            if (++count < tiles.size()) {
                sb.append(",");
            }
            sb.append("\n");
        }
        
        sb.append("]");
        return sb.toString();
    }
}
