package be.thomasmore.oo2.week4_OPL.enums;

import org.junit.jupiter.api.Test;

import static be.thomasmore.oo2.week4_OPL.enums.TransactieType.OPNEMEN;
import static be.thomasmore.oo2.week4_OPL.enums.TransactieType.STORTEN;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TransactieTest {
    @Test
    public void testTransactieStorten() {
        assertEquals(100, STORTEN.voerTransactieUit(0, 100));
        assertEquals(200, STORTEN.voerTransactieUit(100, 100));
    }

    @Test
    public void testTransactieOpnemen() {
        assertEquals(80, OPNEMEN.voerTransactieUit(100, 20));
        assertEquals(0, OPNEMEN.voerTransactieUit(100, 100));
        assertEquals(100, OPNEMEN.voerTransactieUit(100, 200));
    }
}
