package be.thomasmore.oo2.week4_OPL.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CoderingTest {
    @Test
    public void getHexCode() {
        assertEquals("#FF0000", KleurCode.ROOD.getHexCode());
        assertEquals("#00FF00", KleurCode.GROEN.getHexCode());
        assertEquals("#0000FF", KleurCode.BLAUW.getHexCode());
    }

    @Test
    public void getRGBValue() {
        assertEquals("R:255, G:0, B:0", KleurCode.ROOD.getRGBValue());
        assertEquals("R:0, G:255, B:0", KleurCode.GROEN.getRGBValue());
        assertEquals("R:0, G:0, B:255", KleurCode.BLAUW.getRGBValue());
    }
}
