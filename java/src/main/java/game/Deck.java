package game;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Représente la pioche contenant toutes les tuiles de la partie.
 */
public class Deck {

    private List<Tile> tiles;

    /**
     * Construit une nouvelle pioche, l'initialise avec les 72 tuiles
     * standard du jeu et les mélange aléatoirement.
     */
    public Deck() {
        tiles = new ArrayList<>();
        initTiles();
        Collections.shuffle(tiles);
    }

    /**
     * Charge toutes les tuiles spécifiques nécessaires au jeu de base.
     */
   private void initTiles() {
    addTiles("f-f-r-f:A", 2);
    addTiles("f-f-f-f:A",4);
    addTiles("C-C-C-C", 1);
    addTiles("c-frf0-f0-f0rf", 4);
    addTiles("c-f-f-f", 5);

    addTiles("f-C-f-C", 2);
    addTiles("f-c-f-c", 1);
    addTiles("c-f-c-f", 3);
    addTiles("c-c0-f-f", 2);
    addTiles("c-frf0-f0rf-f", 3);

    addTiles("c-f-frf0-rf", 3);
    addTiles("c-frf0-f0rf1-r", 3);// a revoir village
    addTiles("C-C-f-f", 2);
    addTiles("c-c-f-f", 3);
    addTiles("C-frf0-f0rf-C", 2);

    addTiles("c-frf0-f0rf-c", 3);
    addTiles("C-C-f-C", 1);
    addTiles("c-c-f-c", 3);
    addTiles("C-C-frf1-C", 2);
    addTiles("c-c-frf1-c", 1);

    addTiles("frf0-f0-f0rf-f", 8);
    addTiles("f-f-frf0-f0rf", 9);
    addTiles("f-r-r-r", 4);// a revoir village
    addTiles("r-r-r-r", 1);// a revoir village
}

    /**
     * Ajoute plusieurs exemplaires d'une même tuile dans la pioche.
     *
     * @param code le code identifiant la tuile
     * @param count le nombre de tuiles identiques à générer
     */
    private void addTiles(String code, int count) {
        for (int i = 0; i < count; i++) {
            tiles.add(new Tile(code));
        }
    }

    /**
     * Retire et renvoie la première tuile de la pioche.
     *
     * @return la tuile piochée, ou null si la pioche est vide
     */
    public Tile draw() {
        if (tiles.isEmpty())
            return null;

        return tiles.remove(0);
    }

    /**
     * Vérifie si la pioche est épuisée.
     *
     * @return true s'il ne reste aucune tuile, false sinon
     */
    public Boolean isEmpty(){
        return tiles.isEmpty();
    }
}