package be.thomasmore.oo2.week4_OPL.uno_stap1;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KaartenDekTest {
    @Test
    public void neemKaart() {
        KaartenDek dek = new KaartenDek(List.of(UNOKaart.ROOD_1, UNOKaart.ROOD_2, UNOKaart.ROOD_3));
        assertEquals(UNOKaart.ROOD_1, dek.neemKaart());
        assertEquals(UNOKaart.ROOD_2, dek.neemKaart());
        assertEquals(UNOKaart.ROOD_3, dek.neemKaart());
    }
}
