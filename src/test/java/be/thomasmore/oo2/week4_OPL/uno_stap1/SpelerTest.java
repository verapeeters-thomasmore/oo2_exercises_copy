package be.thomasmore.oo2.week4_OPL.uno_stap1;

import org.junit.jupiter.api.Test;

import java.util.List;

import static be.thomasmore.oo2.week4_OPL.uno_stap1.UNOKaart.ROOD_1;
import static be.thomasmore.oo2.week4_OPL.uno_stap1.UNOKaart.ROOD_2;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpelerTest {
    @Test
    public void neemKaart() {
        KaartenDek dek = new KaartenDek(List.of(ROOD_1, ROOD_2, UNOKaart.ROOD_3));
        Speler speler1 = new Speler("Speler 1");

        assertEquals(0, speler1.getAantalKaarten());
        speler1.neemKaart(dek);
        assertEquals(1, speler1.getAantalKaarten());
        assertEquals(ROOD_1, speler1.showKaart(0));

        speler1.neemKaart(dek);
        assertEquals(2, speler1.getAantalKaarten());
        assertEquals(ROOD_1, speler1.showKaart(0));
        assertEquals(ROOD_2, speler1.showKaart(1));
    }
}
