package game;

import game.util.Direction;

import java.util.ArrayList;
import java.util.List;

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
    public String getSide(Direction dir) {
        return getSide(dir.index());
    }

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
