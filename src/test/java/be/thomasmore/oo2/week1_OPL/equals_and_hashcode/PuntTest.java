package be.thomasmore.oo2.week1_OPL.equals_and_hashcode;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class PuntTest {
    @Test
    public void testEquals() {
        Punt p1 = new Punt(1, 2);
        Punt p2 = new Punt(1, 2);
        Punt p3 = new Punt(2, 1);

        assertEquals(p1, p2);
        assertNotEquals(p1, p3);
    }

    @Test
    public void testEqualPuntenInSet() {
        Punt p1 = new Punt(1, 2);
        Punt p2 = new Punt(1, 2);
        Set<Punt> set = new HashSet<>();
        set.add(p1);
        set.add(p2);
//        assertEquals(2, set.size()); //als Punt geen hashcode functie heeft dan is dit 2
        assertEquals(1, set.size());
    }
    @Test
    public void testDifferentPuntenInSet() {
        Punt p1 = new Punt(1, 2);
        Punt p3 = new Punt(2, 1);
        Set<Punt> set = new HashSet<>();
        set.add(p1);
        set.add(p3);
        assertEquals(2, set.size());
    }
}
