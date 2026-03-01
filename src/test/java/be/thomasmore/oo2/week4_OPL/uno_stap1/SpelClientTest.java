package be.thomasmore.oo2.week4_OPL.uno_stap1;

import org.junit.jupiter.api.Test;

import java.util.List;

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

    @Test
    public void speelSpelLine1() {
        String lijn = "B7 G@ Y@ G2 R7 B5 G8 R@ Y8 Y@ Y7 G6 G@ Y2 B3 B6 Y& Y9 B& B+ G+ Y4 R0 Y6 G4 B@ R3 Y0 G0 R5 Y+ R8 G9 B0 B+ G+ R6 B@ Y5 B& G& R4 R& R+ G1 B1 Y& R& R+ B8 Y+ R9 B4 G3 Y1 Y3 B9 G5 G7 R2 B2 R1 G& R@";
        KaartenDek dek = SpelClient.mapLijnNaarKaartenDek(lijn);
        List<Speler> spelers = SpelClient.speelSpel(dek);
        assertEquals(4, spelers.size());
        assertEquals(86, spelers.get(0).totaleWaarde());
        assertEquals(80, spelers.get(1).totaleWaarde());
        assertEquals(61, spelers.get(2).totaleWaarde());
        assertEquals(60, spelers.get(3).totaleWaarde());
    }

    @Test
    public void speelSpelLine2() {
        String lijn = "R2 B5 B9 Y3 B6 G8 R1 Y0 Y& R8 G2 Y5 B7 R@ G6 Y@ R4 G1 Y9 G9 R3 B& G0 B4 Y& G@ G+ Y@ B+ B+ G& B0 B& R+ G5 R9 G4 G& G+ G3 R6 R7 Y6 B8 R& B3 Y2 R0 B@ R5 B2 G7 R& R+ G@ Y8 Y7 Y4 R@ Y1 Y+ B1 Y+ B@";
        KaartenDek dek = SpelClient.mapLijnNaarKaartenDek(lijn);
        List<Speler> spelers = SpelClient.speelSpel(dek);
        assertEquals(4, spelers.size());
        assertEquals(62, spelers.get(0).totaleWaarde());
        assertEquals(82, spelers.get(1).totaleWaarde());
        assertEquals(47, spelers.get(2).totaleWaarde());
        assertEquals(61, spelers.get(3).totaleWaarde());
    }

}
