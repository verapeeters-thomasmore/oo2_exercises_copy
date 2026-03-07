package be.thomasmore.oo2.weekX_OPL.toegangscontrole_stap3;

import java.util.Objects;

public class Lid {
    private final String lidnummer;
    private final String naam;

    public Lid(String lidnummer, String naam) {
        this.lidnummer = lidnummer;
        this.naam = naam;
    }

    public String getLidnummer() {
        return lidnummer;
    }

    public String getNaam() {
        return naam;
    }

    @Override
    public String toString() {
        return naam + " (" + lidnummer + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Lid lid)) return false;
        return Objects.equals(lidnummer, lid.lidnummer) && Objects.equals(naam, lid.naam);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lidnummer, naam);
    }
}
