package be.thomasmore.oo2.week4_OPL.uno_stap1;

import be.thomasmore.oo2.week4_OPL.uno_stap1.KaartenDek;
import be.thomasmore.oo2.week4_OPL.uno_stap1.Spel;
import be.thomasmore.oo2.week4_OPL.uno_stap1.Speler;
import be.thomasmore.oo2.week4_OPL.uno_stap1.UNOKaart;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpelTest {
    private KaartenDek dek = new KaartenDek(List.of(
            UNOKaart.ROOD_1, UNOKaart.ROOD_2, UNOKaart.ROOD_3, UNOKaart.ROOD_4,
            UNOKaart.ROOD_5, UNOKaart.ROOD_6, UNOKaart.ROOD_7, UNOKaart.ROOD_8,
            UNOKaart.GROEN_1, UNOKaart.GROEN_2, UNOKaart.GROEN_3, UNOKaart.GROEN_4,
            UNOKaart.GROEN_5, UNOKaart.GROEN_6, UNOKaart.GROEN_7, UNOKaart.GROEN_8
    ));
    private Speler speler1 = new Speler("Speler 1");
    private Speler speler2 = new Speler("Speler 2");

    @Test
    public void createNew() {
        Spel spel = new Spel(List.of(speler1, speler2), dek);
        assertEquals(0, speler1.getAantalKaarten());
        assertEquals(0, speler2.getAantalKaarten());
    }

    // note: a new instantiation of the Test-class is created for each test-function
    // this means that the private vars are newly created for each test-function

    // note: test can use the function deelKaarten because it is NOT private and it is in the same package
    @Test
    public void deelKaarten() {
        Spel spel = new Spel(List.of(speler1, speler2), dek);
        spel.deelKaarten();

        assertEquals(7, speler1.getAantalKaarten());
        assertEquals(7, speler2.getAantalKaarten());
    }
}
