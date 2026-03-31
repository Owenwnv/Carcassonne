package game.util;

import java.util.Objects;

/**
 * Représente des coordonnées bidimensionnelles (x, y) sur le plateau de jeu.
 */
public class Position {

    private int x;
    private int y;

    /**
     * Construit une nouvelle position avec les coordonnées spécifiées.
     *
     * @param x la coordonnée sur l'axe horizontal
     * @param y la coordonnée sur l'axe vertical
     */
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Récupère la coordonnée X.
     *
     * @return la coordonnée horizontale
     */
    public int getX() {
        return x;
    }

    /**
     * Récupère la coordonnée Y.
     *
     * @return la coordonnée verticale
     */
    public int getY() {
        return y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Position)) return false;
        Position p = (Position) o;
        return x == p.x && y == p.y;
    }

    /**
     * Modifie les coordonnées de la position.
     *
     * @param x la nouvelle coordonnée horizontale
     * @param y la nouvelle coordonnée verticale
     */
    public void setPosition(int x,int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}