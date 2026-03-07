package be.thomasmore.oo2.weekX_OPL.toegangscontrole_stap3;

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
