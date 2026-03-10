package game;

import java.awt.*;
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
    public void printGridBoard(int size) {
        for (int y = size; y >= -size; y--) {
            for (int x = -size; x <= size; x++) {
                System.out.print("+-----");
            }
            System.out.println("+");

            for (int x = -size; x <= size; x++) {
                Tile t = getTile(x, y);
                if (t == null) {
                    System.out.print("|     ");
                } else {
                    System.out.print("|  " + t.getNorth() + "  ");
                }
            }
            System.out.println("|");

            for (int x = -size; x <= size; x++) {
                Tile t = getTile(x, y);
                if (t == null) {
                    System.out.print("|     ");
                } else {
                    System.out.print("|" + t.getWest() + "   " + t.getEast());
                }
            }
            System.out.println("|");

            for (int x = -size; x <= size; x++) {
                Tile t = getTile(x, y);
                if (t == null) {
                    System.out.print("|     ");
                } else {
                    System.out.print("|  " + t.getSouth() + "  ");
                }
            }
            System.out.println("|");
        }

        for (int x = -size; x <= size; x++) {
            System.out.print("+-----");
        }
        System.out.println("+");
    }
}
