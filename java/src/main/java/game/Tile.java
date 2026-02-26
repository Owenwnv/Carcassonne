package game;

public class Tile {

    private String code; // ex: "c-f-c-f"
                         // c = city | f = field | r = road | a = abbaye

    private String meepleOwnerId = null; // null si pas de meeple
    private int meepleZone = -1; // 0 = north | 1 = east | 2 = south | 3 = west | 4 = center (abbaye)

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

    public boolean isBlason() {
        String baseCode = this.code.split(":")[0];
        String[] parts = baseCode.split("-");
        for (String part : parts) {
            if (part.startsWith("C")) return true;
        }
        return false;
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

    public  boolean compatibleSides(String a, String b) {
        String na = a.toLowerCase().replaceAll("[0-9]", "");
        String nb = b.toLowerCase().replaceAll("[0-9]", "");
        return na.equals(nb);
    }

    public boolean hasMeeple() {
        return this.meepleOwnerId != null;
    }

    public boolean placeMeeple(String playerId, int zone) {
        if (hasMeeple()){
            return false;
        }
        this.meepleOwnerId = playerId;
        this.meepleZone = zone;
        return true;
    }

    public String getMeepleOwner() {
        return this.meepleOwnerId;
    }

    public int getMeepleZone() {
        return this.meepleZone;
    }
}
