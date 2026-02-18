package game;

public class Player {

    private String name;
    private Tile drawnTile;
    private int score;
    private int meeples;

    public Player(String name ){
        this.name=name;
        this.drawnTile = null;
        this.meeples = 7;
    }   

    public String getName(){
        return name;
    }

    public void setTile(Tile tile1){
        drawnTile = tile1;
    }

    public Tile getTile(){
        return drawnTile;
    }
    
    public Tile getDrawnTile() { 
        return drawnTile; 
    }
    public void setDrawnTile(Tile tile) { 
        this.drawnTile = tile; 
    }

    public int getScore() { 
        return score;
    }
    
    public void addScore(int score1){
         score += score1 ;
    }

    public int getMeeples(){
        return meeples;
    }

    public boolean hasMeeple() { 
        return meeples > 0; 
    }

    public void placeMeeple() { 
        meeples--; 
    }
    public void returnMeeple() {
        meeples++; 
    }
}