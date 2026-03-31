package game;

import java.util.HashMap;
import java.util.Map;

import game.util.Direction;
import game.util.Position;

/**
 * Représente le plateau de jeu où sont placées les tuiles.
 * Cette classe gère l'historique des placements, la vérification 
 * des règles de voisinage et l'exportation vers l'interface web.
 */
public class Board {

    private Map<Position, Tile> tiles;

    /**
     * Initialise un plateau vide.
     */
    public Board() {
        this.tiles = new HashMap<>();
    }

    /**
     * Vérifie si une position est libre sur le plateau.
     *
     * @param tile la tuile à tester (inutilisée ici mais requise par la signature)
     * @param x la coordonnée X visée
     * @param y la coordonnée Y visée
     * @return true si la case est vide, false si elle est déjà occupée
     */
    public boolean canPlace(Tile tile, int x, int y) {
        return !tiles.containsKey(new Position(x, y));
    }

    /**
     * Pose de force une tuile sur le plateau à une coordonnée précise.
     *
     * @param tile la tuile à poser
     * @param x la coordonnée X
     * @param y la coordonnée Y
     */
    public void place(Tile tile, int x, int y) {
        tiles.put(new Position(x, y), tile);
    }

    /**
     * Récupère la tuile se trouvant à une coordonnée spécifique.
     *
     * @param x la coordonnée X
     * @param y la coordonnée Y
     * @return la tuile trouvée, ou null si la case est vide
     */
    public Tile getTile(int x, int y) {
        return tiles.get(new Position(x, y));
    }

    /**
     * Vérifie que le placement d'une tuile respecte bien les règles 
     * d'adjacence avec les tuiles voisines existantes.
     *
     * @param tile la tuile que le joueur souhaite poser
     * @param x la coordonnée X visée
     * @param y la coordonnée Y visée
     * @return true si le coup est légal, false sinon
     */
    public boolean checkNeighbors(Tile tile, int x, int y) {
        if (tiles.containsKey(new Position(x, y))) return false;
        return hasValidNeighbors(tile, x, y);
    }

    /**
     * Algorithme interne vérifiant que la tuile est connectée à au moins 
     * une tuile existante et qu'aucun de ses bords ne crée d'incohérence topologique.
     *
     * @param tile la tuile à vérifier
     * @param x la coordonnée X visée
     * @param y la coordonnée Y visée
     * @return true si le voisinage est valide, false en cas de conflit
     */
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

    /**
     * Vérifie la compatibilité stricte entre le bord d'une tuile et le bord 
     * opposé de sa voisine.
     *
     * @param tile la tuile à vérifier
     * @param neighbor la tuile voisine adjacente
     * @param dir la direction où se trouve la voisine par rapport à la tuile
     * @return true si les segments des bords correspondent parfaitement
     */
    private boolean compatibleWithNeighbor(Tile tile, Tile neighbor, Direction dir) {
        assert dir.opposite() != null;
        return tile.compatibleSides(
                tile.getSegmentsOnSide(dir),
                neighbor.getSegmentsOnSide(dir.opposite())
        );
    }

    /**
     * Parcourt l'intégralité du plateau et le convertit en format texte JSON.
     *
     * @return une chaîne de caractères représentant l'état du plateau en JSON
     */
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