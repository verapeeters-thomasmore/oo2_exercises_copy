package be.thomasmore.oo2.week4_OPL.uno_stap1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpelClientTest {
    @Test
    public void mapLijnNaarKaartenDek() {
        String lijn = "B7 G@ Y@ G2 R7";
        KaartenDek dek = SpelClient.mapLijnNaarKaartenDek(lijn);
        assertEquals(UNOKaart.BLAUW_7, dek.neemKaart());
        assertEquals(UNOKaart.GROEN_SKIP, dek.neemKaart());
        assertEquals(UNOKaart.GEEL_SKIP, dek.neemKaart());
        assertEquals(UNOKaart.GROEN_2, dek.neemKaart());
        assertEquals(UNOKaart.ROOD_7, dek.neemKaart());
    }

}
