package be.thomasmore.oo2.week4_OPL.enums;

import org.junit.jupiter.api.Test;

public class DagTest {
    public void checkWeekend(Dag dag) {
        if ( dag == Dag.ZATERDAG || dag == Dag.ZONDAG)
            System.out.println( dag + " het is weekend");
        else
            System.out.println( dag + " het is geen weekend");
    }

    @Test
    public void weekendTest() {
        checkWeekend(Dag.ZATERDAG);
        checkWeekend(Dag.WOENSDAG);
        checkWeekend(Dag.MAANDAG);
    }
}
