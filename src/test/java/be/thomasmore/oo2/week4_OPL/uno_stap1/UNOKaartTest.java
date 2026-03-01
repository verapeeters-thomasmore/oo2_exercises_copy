package be.thomasmore.oo2.week4_OPL.uno_stap1;

import org.junit.jupiter.api.Test;

import static be.thomasmore.oo2.week4_OPL.uno_stap1.UNOKaart.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UNOKaartTest {
    @Test
    public void fromCode() {
        assertEquals(ROOD_0, UNOKaart.fromCode("R0"));
        assertEquals(BLAUW_4, UNOKaart.fromCode("B4"));
        assertEquals(GROEN_DRAAI, UNOKaart.fromCode("G&"));
        assertEquals(GEEL_SKIP, UNOKaart.fromCode("Y@"));
        assertEquals(ROOD_PLUS2, UNOKaart.fromCode("R+"));
    }

    @Test
    public void fromCodeCornerCases() {
        assertThrows(IllegalArgumentException.class, () -> UNOKaart.fromCode(""));
        assertThrows(IllegalArgumentException.class, () -> UNOKaart.fromCode("hahaha"));
        assertThrows(IllegalArgumentException.class, () -> UNOKaart.fromCode("r0"));
        assertThrows(IllegalArgumentException.class, () -> UNOKaart.fromCode(null));
    }

    @Test
    public void getWaarde() {
        assertEquals(0, ROOD_0.getWaarde());
        assertEquals(4, BLAUW_4.getWaarde());
        assertEquals(9, GROEN_9.getWaarde());
        assertEquals(20, GROEN_DRAAI.getWaarde());
        assertEquals(20, GROEN_SKIP.getWaarde());
        assertEquals(20, GROEN_PLUS2.getWaarde());
    }
    @Test
    public void isGeldigOp() {
        assertEquals(0, ROOD_0.isGeldigOp(ROOD_0));
        assertEquals(4, BLAUW_4.getWaarde());
        assertEquals(9, GROEN_9.getWaarde());
        assertEquals(20, GROEN_DRAAI.getWaarde());
        assertEquals(20, GROEN_SKIP.getWaarde());
        assertEquals(20, GROEN_PLUS2.getWaarde());
    }
}
