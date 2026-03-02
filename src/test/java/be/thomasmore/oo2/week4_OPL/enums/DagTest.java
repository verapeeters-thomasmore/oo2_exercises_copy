package be.thomasmore.oo2.week4_OPL.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DagTest {
    public boolean checkWeekend(Dag dag) {
        return dag == Dag.ZATERDAG || dag == Dag.ZONDAG;
    }

    @Test
    public void weekendTest() {
        assertEquals(true, checkWeekend(Dag.ZATERDAG));
        assertEquals(true, checkWeekend(Dag.ZONDAG));
        assertEquals(false, checkWeekend(Dag.MAANDAG));
        assertEquals(false, checkWeekend(Dag.WOENSDAG));
    }
}
