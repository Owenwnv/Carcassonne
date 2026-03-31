package game;

import java.util.ArrayList;
import java.util.List;

import game.util.Direction;

/**
 * Représente une tuile de jeu avec sa topologie, sa rotation et 
 * le positionnement éventuel d'un meeple.
 */
public class Tile {

    private String code; // ex: "c-f-c-f"
                         // c = city | f = field | r = road | a = abbaye

    private String meepleOwnerId = null; // null si pas de meeple
    private int meepleZone = -1; // 0 = north | 1 = east | 2 = south | 3 = west | 4 = center (abbaye)

    /**
     * Construit une nouvelle tuile à partir d'un code de topologie.
     *
     * @param code la chaîne descriptive de la tuile
     */
    public Tile(String code) {
        this.code = code;
    }

    /**
     * Récupère le code descriptif de la tuile.
     *
     * @return le code de la tuile
     */
    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return code;
    }

    /**
     * Vérifie si la tuile possède un blason (lettre majuscule 'C').
     *
     * @return true si la tuile comporte un blason, false sinon
     */
    public boolean isBlason() {
        String baseCode = this.code.split(":")[0];
        String[] parts = baseCode.split("-");
        for (String part : parts) {
            if (part.startsWith("C")) return true;
        }
        return false;
    }

    /**
     * Récupère la chaîne descriptive d'un bord spécifique de la tuile.
     *
     * @param index l'index du bord (0=Nord, 1=Est, 2=Sud, 3=Ouest)
     * @return la description du bord demandé
     */
    public String getSide(int index) {
        String baseCode = this.code.split(":")[0]; 
        String[] parts = baseCode.split("-");
        return parts[index];
    }

    /**
     * Récupère la description du bord Nord.
     *
     * @return le bord Nord
     */
    public String getNorth() {
        return getSide(0);
    }

    /**
     * Récupère la description du bord Est.
     *
     * @return le bord Est
     */
    public String getEast() {
        return getSide(1);
    }

    /**
     * Récupère la description du bord Sud.
     *
     * @return le bord Sud
     */
    public String getSouth() {
        return getSide(2);
    }

    /**
     * Récupère la description du bord Ouest.
     *
     * @return le bord Ouest
     */
    public String getWest() {
        return getSide(3);
    }

    /**
     * Tourne la tuile de 90 degrés vers la droite.
     */
    public void rotateRight() {
        String baseCode = this.code.split(":")[0];
        String suffix = this.code.contains(":") ? this.code.substring(this.code.indexOf(":")) : "";
        String[] p = baseCode.split("-");
        this.code = p[3] + "-" + p[0] + "-" + p[1] + "-" + p[2] + suffix;
    }

    /**
     * Vérifie si la tuile contient une abbaye.
     *
     * @return true si le code se termine par ":A"
     */
    public boolean hasAbbaye() {
        return this.code.endsWith(":A");
    }

    /**
     * Vérifie si deux bords sont structurellement compatibles pour un placement.
     *
     * @param sideA les segments du bord de la première tuile
     * @param sideB les segments du bord de la seconde tuile
     * @return true s'ils peuvent être connectés, false sinon
     */
    public boolean compatibleSides(List<String> sideA, List<String> sideB) {
        if (sideA.size() != sideB.size()) return false;
        int n = sideA.size();
        for (int i = 0; i < n; i++) {
            String a = sideA.get(i).toLowerCase().replaceAll("[0-9]", "");
            String b = sideB.get(n - 1 - i).toLowerCase().replaceAll("[0-9]", "");
            if (!a.equals(b)) return false;
        }
        return true;
    }

    /**
     * Vérifie si la tuile contient déjà un meeple.
     *
     * @return true si un meeple y est posé
     */
    public boolean hasMeeple() {
        return this.meepleOwnerId != null;
    }

    /**
     * Tente de placer un meeple sur une zone spécifique de la tuile.
     *
     * @param playerId l'identifiant du joueur plaçant le meeple
     * @param zone l'index de la zone visée
     * @return true si le placement a réussi, false si la tuile est déjà occupée
     */
    public boolean placeMeeple(String playerId, int zone) {
        if (hasMeeple()){
            return false;
        }
        this.meepleOwnerId = playerId;
        this.meepleZone = zone;
        return true;
    }

    /**
     * Récupère l'identifiant du joueur possédant le meeple sur cette tuile.
     *
     * @return l'identifiant du joueur, ou null s'il n'y a pas de meeple
     */
    public String getMeepleOwner() {
        return this.meepleOwnerId;
    }

    /**
     * Récupère la zone sur laquelle le meeple est placé.
     *
     * @return l'index de la zone occupée
     */
    public int getMeepleZone() {
        return this.meepleZone;
    }

    /**
     * Découpe un bord spécifique de la tuile en différents sous-segments.
     *
     * @param dir la direction du bord à analyser
     * @return une liste contenant les éléments constituant le bord
     */
    public List<String> getSegmentsOnSide(Direction dir) {
        String border = getSide(dir.index());
        List<String> segments = new ArrayList<>();
        int i = 0;
        while (i < border.length()) {
            StringBuilder seg = new StringBuilder();
            seg.append(border.charAt(i++));
            if (i < border.length() && Character.isDigit(border.charAt(i))) {
                seg.append(border.charAt(i++));
            }
            segments.add(seg.toString());
        }
        return segments;
    }

    /**
     * Récupère la chaîne descriptive du bord selon une direction donnée.
     *
     * @param dir la direction souhaitée
     * @return la description du bord
     */
    public String getSide(Direction dir) {
        return getSide(dir.index());
    }

    /**
     * Renvoie une représentation visuelle basique de la tuile sur 3 lignes.
     *
     * @return un tableau de chaînes représentant le motif de la tuile
     */
    public String[] visual() {
        String n = getNorth();
        String s = getSouth();
        String e = getEast();
        String w = getWest();
        return new String[]{
            "  " + n + "  ",
            w + "   " + e,
            "  " + s + "  "
        };
    }
}