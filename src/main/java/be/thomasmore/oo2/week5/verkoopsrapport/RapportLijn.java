package be.thomasmore.oo2.week5.verkoopsrapport;

import java.time.LocalDate;
import java.util.Map;

public record RapportLijn(LocalDate datum, String klantNaam, String categorie, Map<String, Double> verkoop, VerkoopStatus status) {
}
