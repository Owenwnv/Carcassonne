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

    public boolean isBlason(){
        return "C".equals(this.code);
    }

    public String getSide(int index) {
        String baseCode = this.code.split(":")[0]; 
        String[] parts = baseCode.split("-");
        return parts[index];
    }

    public String getNorth() {
        return getSide(0);
    }

    public String getEast() {
        return getSide(1);
    }

    public String getSouth() {
        return getSide(2);
    }

    public String getWest() {
        return getSide(3);
    }

    public void rotateRight() {
        String baseCode = this.code.split(":")[0];
        String suffix = this.code.contains(":") ? this.code.substring(this.code.indexOf(":")) : "";
        String[] p = baseCode.split("-");
        this.code = p[3] + "-" + p[0] + "-" + p[1] + "-" + p[2] + suffix;
    }

    public boolean hasAbbaye() {
        return this.code.endsWith(":A");
    }
}
