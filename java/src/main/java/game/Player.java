package game;

/**
 * Représente un joueur au sein d'une partie, en gérant son score,
 * sa réserve de meeples et les tuiles qu'il pioche.
 */
public class Player {

    private String name;
    private Tile drawnTile;
    private int score;
    private int meeples;

    /**
     * Initialise un nouveau joueur avec un nom et une réserve de 7 meeples.
     *
     * @param name le nom du joueur
     */
    public Player(String name ){
        this.name=name;
        this.drawnTile = null;
        this.meeples = 7;
    }   

    /**
     * Récupère le nom du joueur.
     *
     * @return le nom du joueur
     */
    public String getName(){
        return name;
    }

    /**
     * Assigne une tuile spécifique au joueur.
     *
     * @param tile1 la tuile à assigner
     */
    public void setTile(Tile tile1){
        drawnTile = tile1;
    }

    /**
     * Récupère la tuile assignée au joueur.
     *
     * @return la tuile
     */
    public Tile getTile(){
        return drawnTile;
    }
    
    /**
     * Récupère la dernière tuile piochée par le joueur.
     *
     * @return la tuile piochée
     */
    public Tile getDrawnTile() { 
        return drawnTile; 
    }

    /**
     * Enregistre la tuile que le joueur vient de piocher.
     *
     * @param tile la tuile piochée
     */
    public void setDrawnTile(Tile tile) { 
        this.drawnTile = tile; 
    }

    /**
     * Récupère le score actuel du joueur.
     *
     * @return le score du joueur
     */
    public int getScore() { 
        return score;
    }
    
    /**
     * Ajoute des points au score du joueur.
     *
     * @param score1 les points à ajouter
     */
    public void addScore(int score1){
         score += score1 ;
    }

    /**
     * Récupère le nombre de meeples actuellement disponibles pour ce joueur.
     *
     * @return le nombre de meeples en réserve
     */
    public int getMeeples(){
        return meeples;
    }

    /**
     * Vérifie si le joueur possède encore au moins un meeple en réserve.
     *
     * @return true si le joueur peut placer un meeple, false sinon
     */
    public boolean hasMeeple() { 
        return meeples > 0; 
    }

    /**
     * Retire un meeple de la réserve du joueur (lors d'un placement).
     */
    public void placeMeeple() { 
        meeples--; 
    }

    /**
     * Rend un meeple à la réserve du joueur (lorsqu'une zone est complétée).
     */
    public void returnMeeple() {
        meeples++; 
    }
}