package game.util;

/**
 * Énumération représentant les quatre points cardinaux (Nord, Est, Sud, Ouest)
 * et fournissant des méthodes de calcul de déplacement.
 */
public enum Direction {
    NORTH(0, 1), EAST(1, 0), SOUTH(0, -1), WEST(-1, 0);

    private final int dx;
    private final int dy;

    /**
     * Construit une direction avec ses modificateurs de coordonnées.
     *
     * @param dx le décalage sur l'axe X
     * @param dy le décalage sur l'axe Y
     */
    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    /**
     * Calcule la position adjacente dans cette direction à partir de coordonnées données.
     *
     * @param x la coordonnée de départ en X
     * @param y la coordonnée de départ en Y
     * @return la nouvelle position décalée dans cette direction
     */
    public Position offset(int x, int y) {
        return new Position(x + dx, y + dy);
    }

    /**
     * Récupère la direction diamétralement opposée.
     *
     * @return la direction opposée (ex: SUD pour NORD)
     */
    public Direction opposite() {
        switch (this) {
            case NORTH: return SOUTH;
            case SOUTH: return NORTH;
            case EAST:  return WEST;
            case WEST:  return EAST;
            default: return null;
        }
    }

    /**
     * Récupère l'index ordinal de cette direction.
     *
     * @return l'index (0 pour NORD, 1 pour EST, etc.)
     */
    public int index() {
        return this.ordinal();
    }
}