package be.thomasmore.oo2.week4_OPL.uno_stap1;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpelerTest {
    @Test
    public void neemKaart() {
        KaartenDek dek = new KaartenDek(List.of(UNOKaart.ROOD_1, UNOKaart.ROOD_2, UNOKaart.ROOD_3));
        Speler speler1 = new Speler("Speler 1");

        assertEquals(0, speler1.getAantalKaarten());
        speler1.neemKaart(dek);
        assertEquals(1, speler1.getAantalKaarten());
        assertEquals(UNOKaart.ROOD_1, speler1.showKaart(0));

        speler1.neemKaart(dek);
        assertEquals(2, speler1.getAantalKaarten());
        assertEquals(UNOKaart.ROOD_1, speler1.showKaart(0));
        assertEquals(UNOKaart.ROOD_2, speler1.showKaart(1));
    }
    @Test
    public void totaleWaarde() {
        KaartenDek dek = new KaartenDek(List.of(UNOKaart.ROOD_1, UNOKaart.ROOD_2, UNOKaart.ROOD_3));
        Speler speler1 = new Speler("Speler 1");

        assertEquals(0, speler1.totaleWaarde());
        speler1.neemKaart(dek);
        assertEquals(1, speler1.totaleWaarde());
        speler1.neemKaart(dek);
        assertEquals(3, speler1.totaleWaarde());
    }
}
