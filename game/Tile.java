package game;

public class Tile {

    private String code; // ex: "c-f-c-f"
                         // c = city | f = field | r = road | a = abbaye

    public Tile(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    @Override
    public String toString() {
        return code;
    }
}
