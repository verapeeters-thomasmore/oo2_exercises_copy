package be.thomasmore.oo2.week4_OPL.uno_stap2;

import java.util.Arrays;

public enum UNOKaart {
    ROOD_0("R0",0), GROEN_0("G0",0), GEEL_0("Y0",0), BLAUW_0("B0",0),
    ROOD_1("R1",1), GROEN_1("G1",1), GEEL_1("Y1",1), BLAUW_1("B1",1),
    ROOD_2("R2",2), GROEN_2("G2",2), GEEL_2("Y2",2), BLAUW_2("B2",2),
    ROOD_3("R3",3), GROEN_3("G3",3), GEEL_3("Y3",3), BLAUW_3("B3",3),
    ROOD_4("R4",4), GROEN_4("G4",4), GEEL_4("Y4",4), BLAUW_4("B4",4),
    ROOD_5("R5",5), GROEN_5("G5",5), GEEL_5("Y5",5), BLAUW_5("B5",5),
    ROOD_6("R6",6), GROEN_6("G6",6), GEEL_6("Y6",6), BLAUW_6("B6",6),
    ROOD_7("R7",7), GROEN_7("G7",7), GEEL_7("Y7",7), BLAUW_7("B7",7),
    ROOD_8("R8",8), GROEN_8("G8",8), GEEL_8("Y8",8), BLAUW_8("B8",8),
    ROOD_9("R9",9), GROEN_9("G9",9), GEEL_9("Y9",9), BLAUW_9("B9",9),
    ROOD_SKIP("R@", 20), GROEN_SKIP("G@", 20), GEEL_SKIP("Y@", 20), BLAUW_SKIP("B@", 20),
    ROOD_DRAAI("R&", 20), GROEN_DRAAI("G&", 20), GEEL_DRAAI("Y&", 20), BLAUW_DRAAI("B&", 20),
    ROOD_PLUS2("R+", 20), GROEN_PLUS2("G+", 20), GEEL_PLUS2("Y+", 20), BLAUW_PLUS2("B+", 20),
    ;

    private final String code;
    private final int waarde;

    UNOKaart(String code, int waarde) {
        this.code = code;
        this.waarde = waarde;
    }

    public static UNOKaart fromCode(String code) {
        return Arrays.stream(values()).filter(value -> value.code.equals(code)).findFirst().orElseThrow(IllegalArgumentException::new);
    }

    public int getWaarde() {
        return waarde;
    }

    public boolean isGeldigOp(UNOKaart laatsteKaart) {
        return code.charAt(0) == laatsteKaart.code.charAt(0) || code.charAt(1) == laatsteKaart.code.charAt(1);
    }
}
