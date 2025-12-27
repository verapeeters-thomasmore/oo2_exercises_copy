package be.thomasmore.oo2.week1_OPL.toegangscontrole;

public class Inschrijving {
    private final String lidnummer;
    private final String rol;

    public Inschrijving(String lidnummer, String rol) {
        this.lidnummer = lidnummer;
        this.rol = rol;
    }

    public String getLidnummer() {
        return lidnummer;
    }
    public String getRol() {
        return rol;
    }
}
