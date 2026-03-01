package be.thomasmore.oo2.week4_OPL.enums;

import java.io.Serializable;

public enum KleurCode implements Codering {
    ROOD("#FF0000"),
    GROEN("#00FF00"),
    BLAUW("#0000FF");

    private final String hexCode;

    KleurCode(String hexCode) {
        this.hexCode = hexCode;
    }

    @Override
    public String getRGBValue() {
        int r = Integer.valueOf(hexCode.substring(1, 3), 16);
        int g = Integer.valueOf(hexCode.substring(3, 5), 16);
        int b = Integer.valueOf(hexCode.substring(5, 7), 16);
        return "R:" + r + ", G:" + g + ", B:" + b;
    }

    @Override
    public String getHexCode() {
        return hexCode;
    }

}
