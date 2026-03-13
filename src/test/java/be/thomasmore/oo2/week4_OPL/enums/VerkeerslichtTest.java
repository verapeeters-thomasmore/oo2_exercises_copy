package be.thomasmore.oo2.week4_OPL.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class VerkeerslichtTest {
    @Test
    public void testVerkeersLicht() {
        assertEquals(30, VerkeersLicht.ROOD.getDuurSeconden());
        assertEquals(30, VerkeersLicht.GROEN.getDuurSeconden());
        assertEquals(5, VerkeersLicht.GEEL.getDuurSeconden());
    }
}
