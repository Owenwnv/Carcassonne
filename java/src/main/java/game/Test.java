package src.main.java.game;

public class Test {

    public static void main(String[] args) {
        Board board = new Board();
        int success = 0;
        int actions = 0;

        System.out.println("=== Scenario Carcassonne (simulation de partie) ===");
        System.out.println();

        // Tour 1 - Alice place la tuile de depart au centre.
        Tile start = new Tile("a-f-f-f");
        actions++;
        if (board.canPlace(start, 0, 0) && board.checkNeighbors(start, 0, 0)) {
            board.place(start, 0, 0);
            success++;
            System.out.println("Tour 1 - Alice place la tuile depart en (0,0) : OK");
        } else {
            System.out.println("Tour 1 - Alice ne peut pas placer la tuile depart : KO");
        }

        // Tour 2 - Bob essaie de poser sur une case occupee (doit etre refuse).
        Tile bobFail = new Tile("f-f-f-f");
        actions++;
        if (!board.canPlace(bobFail, 0, 0)) {
            success++;
            System.out.println("Tour 2 - Bob tente (0,0) deja occupe : refuse (OK)");
        } else {
            System.out.println("Tour 2 - Bob a pu poser sur une case occupee : KO");
        }

        // Tour 3 - Bob veut poser une route a l'est; orientation initiale invalide puis rotation.
        Tile road = new Tile("f-r-f-r");
        actions++;
        boolean beforeRotate = board.checkNeighbors(road, 1, 0);
        road.rotateRight();
        boolean afterRotate = board.checkNeighbors(road, 1, 0);
        if (!beforeRotate && afterRotate && board.canPlace(road, 1, 0)) {
            board.place(road, 1, 0);
            success++;
            System.out.println("Tour 3 - Bob tourne la tuile route puis la pose en (1,0) : OK");
        } else {
            System.out.println("Tour 3 - Placement de la route impossible : KO");
        }

        // Tour 4 - Charly pose une ville au nord de la tuile de depart.
        Tile cityNorth = new Tile("c-c-a-c");
        actions++;
        if (board.canPlace(cityNorth, 0, -1) && board.checkNeighbors(cityNorth, 0, -1)) {
            board.place(cityNorth, 0, -1);
            success++;
            System.out.println("Tour 4 - Charly pose une ville en (0,-1) : OK");
        } else {
            System.out.println("Tour 4 - Ville nord invalide : KO");
        }

        // Tour 5 - David tente une tuile incompatible (deux voisins a respecter).
        Tile badCorner = new Tile("f-f-r-r");
        actions++;
        if (!board.checkNeighbors(badCorner, 1, -1)) {
            success++;
            System.out.println("Tour 5 - David tente une tuile incompatible en (1,-1) : refuse (OK)");
        } else {
            System.out.println("Tour 5 - La tuile incompatible a ete acceptee : KO");
        }

        // Tour 6 - David corrige avec une bonne tuile coin compatible.
        Tile goodCorner = new Tile("f-f-r-c");
        actions++;
        if (board.canPlace(goodCorner, 1, -1) && board.checkNeighbors(goodCorner, 1, -1)) {
            board.place(goodCorner, 1, -1);
            success++;
            System.out.println("Tour 6 - David pose la bonne tuile coin en (1,-1) : OK");
        } else {
            System.out.println("Tour 6 - La bonne tuile coin a ete refusee : KO");
        }

        // Verification finale d'etat de plateau avec getTile.
        actions++;
        if (board.getTile(1, -1) == goodCorner && board.getTile(2, 2) == null) {
            success++;
            System.out.println("Verification finale getTile (tuile presente + case vide) : OK");
        } else {
            System.out.println("Verification finale getTile : KO");
        }

        System.out.println();
        System.out.println("Scenario termine : " + success + "/" + actions + " etapes valides.");
    }
}
