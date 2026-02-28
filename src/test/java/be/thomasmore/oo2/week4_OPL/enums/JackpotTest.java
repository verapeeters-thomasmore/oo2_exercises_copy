package be.thomasmore.oo2.week4_OPL.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JackpotTest {
    public static int berekenBonus(JackpotNiveau niveau, int inzet) {
        int factor = 0;
        if (niveau == JackpotNiveau.BRONS)
            factor = 2;
        else if (niveau == JackpotNiveau.ZILVER)
            factor = 5;
        else if (niveau == JackpotNiveau.GOUD)
            factor = 10;
        else
            throw new RuntimeException("missing case for jackpot niveau" + niveau);

        if (inzet < niveau.getMinimaleInzet()) return 0;
        return inzet * factor;
    }

    @Test
    public void testJackpotNiveau() {
        assertEquals(0, berekenBonus(JackpotNiveau.BRONS, 5));
        assertEquals(20, berekenBonus(JackpotNiveau.BRONS, 10));
        assertEquals(40, berekenBonus(JackpotNiveau.BRONS, 20));
        assertEquals(0, berekenBonus(JackpotNiveau.ZILVER, 20));
        assertEquals(125, berekenBonus(JackpotNiveau.ZILVER, 25));
        assertEquals(500, berekenBonus(JackpotNiveau.ZILVER, 100));
        assertEquals(0, berekenBonus(JackpotNiveau.GOUD, 30));
        assertEquals(500, berekenBonus(JackpotNiveau.GOUD, 50));
        assertEquals(1000, berekenBonus(JackpotNiveau.GOUD, 100));
    }
}
