package game.util;

public enum Direction {
    NORTH, EAST, SOUTH, WEST;

    public Direction opposite() {
        switch (this) {
            case NORTH: return SOUTH;
            case SOUTH: return NORTH;
            case EAST:  return WEST;
            case WEST:  return EAST;
            default: return null ;
        }
    }

    public int index() {
        return this.ordinal();
    }
}