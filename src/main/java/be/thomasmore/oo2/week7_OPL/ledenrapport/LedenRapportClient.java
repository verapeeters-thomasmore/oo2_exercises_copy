package be.thomasmore.oo2.week7_OPL.ledenrapport;

import be.thomasmore.oo2.utilities.FileUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

public class LedenRapportClient {

    public static void main(String[] args) {
        LedenRapport ledenRapport = new LedenRapport();

        IntStream.range(2021, 2024).forEach(jaar -> {
            List<Lid> ledenVorigJaar = FileUtils.readAndMapCSV("week7/leden" + (jaar - 1) + ".csv", parts -> new Lid(parts[0], parts[1], parts[2], LocalDate.parse(parts[3])));
            List<Lid> ledenHuidigJaar = FileUtils.readAndMapCSV("week7/leden" + jaar + ".csv", parts -> new Lid(parts[0], parts[1], parts[2], LocalDate.parse(parts[3])));
            List<LidEvent> rapport = ledenRapport.genereerRapport(jaar, new ArrayList<>(ledenVorigJaar), new ArrayList<>(ledenHuidigJaar));
            rapport.forEach(System.out::println);
            System.out.println();
        });
    }
}
