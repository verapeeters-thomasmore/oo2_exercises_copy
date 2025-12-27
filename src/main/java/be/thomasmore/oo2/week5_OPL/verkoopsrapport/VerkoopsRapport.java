package be.thomasmore.oo2.week5_OPL.verkoopsrapport;

import be.thomasmore.oo2.utilities.FileUtils;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class VerkoopsRapport {
    public void maakRapport(LocalDate datumVan, LocalDate datumTot) {
        // 1. Haal de data op en filter één keer op datum
        List<RapportLijn> gefilterdeLijnen = FileUtils.readAndMapCSV("week5/verkopen.csv", this::mapNaarRapportLijn)
                .stream()
                .dropWhile(lijn -> lijn.datum().isBefore(datumVan))
                .takeWhile(lijn -> lijn.datum().isBefore(datumTot.plusDays(1)))
                .filter(lijn -> lijn.status() == VerkoopStatus.COMPLETED)
                .toList();

        // 2. Omzet per klant
        Map<String, Double> omzetPerKlant = gefilterdeLijnen.stream()
                .collect(Collectors.groupingBy(
                                RapportLijn::klantNaam,
                                Collectors.summingDouble(lijn -> lijn.verkoop().values().stream().mapToDouble(Double::doubleValue).sum())
                        )
                );

        // 3. Omzet per categorie
        Map<String, Double> omzetPerCategorie = gefilterdeLijnen.stream()
                .collect(Collectors.groupingBy(
                                RapportLijn::categorie,
                                Collectors.summingDouble(lijn -> lijn.verkoop().values().stream().mapToDouble(Double::doubleValue).sum())
                        )
                );

        // 4. Top 5 best verkochte producten
        // We gebruiken flatMap om de Map<Product, Prijs> om te zetten naar een stream van entries
        Map<String, Double> top5Producten = gefilterdeLijnen.stream()
                .flatMap(lijn -> lijn.verkoop().entrySet().stream())
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        Collectors.summingDouble(Map.Entry::getValue)
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed()) // Sorteer hoog naar laag
                .limit(5) // Neem de eerste 5
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1, LinkedHashMap::new) // Behoud de sorteervolgorde
                );

        // Rapportage
        System.out.println("=================================================================");
        System.out.println("== MANAGEMENT RAPPORT (vanaf " + datumVan + " tot en met " + datumTot + ") ==");
        System.out.println("=================================================================\n");

        System.out.println("Omzet per klant:");
        System.out.println("----------------");
        omzetPerKlant.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach((klantOmzet) -> System.out.printf("%s: €%.2f%n", klantOmzet.getKey(), klantOmzet.getValue()));
        System.out.println("\n");

        System.out.println("Omzet per categorie:");
        System.out.println("----------------");
        omzetPerCategorie.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach((categorieOmzet) -> System.out.printf("%s: €%.2f%n", categorieOmzet.getKey(), categorieOmzet.getValue()));
        System.out.println("\n");

        System.out.println("Top 5 Producten (op basis van omzet):");
        System.out.println("-------------------------------------");
        top5Producten.forEach((product, omzet) -> System.out.printf("%s: €%.2f%n", product, omzet));
        System.out.println("\n");

        System.out.println("=================================================================");
    }

    private RapportLijn mapNaarRapportLijn(String[] parts) {
        return new RapportLijn(
                LocalDate.parse(parts[0]),
                parts[1],
                parts[2],
                mapNaarVerkoop(parts[3]),
                VerkoopStatus.valueOf(parts[4])
                );
    }

    private Map<String, Double> mapNaarVerkoop(String verkoopString) {
        String[] parts = verkoopString.split(",");
        Map<String, Double> verkoop = new HashMap<>();
        for (String part : parts) {
            String[] verkoopParts = part.split(":");
            verkoop.put(verkoopParts[0], Double.parseDouble(verkoopParts[1]));
        }
        return verkoop;
    }

    public static void main(String[] args) {
        new VerkoopsRapport().maakRapport(LocalDate.of(2025, 1, 15), LocalDate.of(2025, 1, 25));
    }
}
