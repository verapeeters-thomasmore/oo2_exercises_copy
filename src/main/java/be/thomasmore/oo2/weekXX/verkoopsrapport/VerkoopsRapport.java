package be.thomasmore.oo2.weekXX.verkoopsrapport;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public class VerkoopsRapport {
    public void maakRapport(LocalDate datumVan, LocalDate datumTot) {
        // 1. Haal de data op en filter één keer op datum
        List<RapportLijn> gefilterdeLijnen;

        // 2. Omzet per klant
        Map<String, Double> omzetPerKlant;

        // 3. Omzet per categorie
        Map<String, Double> omzetPerCategorie;

        // 4. Top 5 best verkochte producten
        Map<String, Double> top5Producten;

        // Rapportage
        System.out.println("=================================================================");
        System.out.println("== MANAGEMENT RAPPORT (vanaf " + datumVan + " tot en met " + datumTot + ") ==");
        System.out.println("=================================================================\n");

        System.out.println("Omzet per klant:");
        System.out.println("----------------");
        System.out.println("\n");

        System.out.println("Omzet per categorie:");
        System.out.println("----------------");
        System.out.println("\n");

        System.out.println("Top 5 Producten (op basis van omzet):");
        System.out.println("-------------------------------------");
        System.out.println("\n");

        System.out.println("=================================================================");
    }

    public static void main(String[] args) {
        new VerkoopsRapport().maakRapport(LocalDate.of(2025, 1, 15), LocalDate.of(2025, 1, 25));
    }
}
