package game;

public class Player {

    private int score;
    private int meeples;
    private String name;
    private Tile drawnTile;

    public Player(String name ){
        this.name=name;
        this.drawnTile = null;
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
}