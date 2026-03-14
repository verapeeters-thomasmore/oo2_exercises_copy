package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class SensorAnalysisTest {

    private final SensorAnalysis analysis = new SensorAnalysis();
    private final List<String> inputData = List.of(
            "S1;2026-01-01;22.5", "S2;2026-01-01;18.1", "S1;2026-01-02;23.0", "S3;2026-01-02;-15.4",
            "S2;2026-01-03;19.5", "FOUT;2026-01-03", "S1;2026-01-04;tekst", "S4;2026-01-05;88.2",
            "S1;2026-01-05;21.9", "S3;2026-01-06;-99.9", "S2;2026-01-07;20.1", "S1;2026-01-07;-105.0",
            "S4;2026-01-08;87.5", "S5;2026-01-09;0.0", "S2;2026-01-10;19.8", "S1;2026-01-11;22.2",
            "S3;2026-01-12;-10.0", "S4;2026-01-13;90.1", "S2;2026-01-14;20.5", "S5;2026-01-15;5.5",
            "S1;foute-datum;10.0", "S2;2026-01-16;12.3"
    );

    @Test
    void testInvalidSensorValue() {
        assertThrows(IllegalArgumentException.class, () -> new SensorData("S1", LocalDate.now(), -500));
    }

    @Test
    void testParseExtendedCsvData() {
        analysis.parseAndAddCsvData(inputData);
        assertEquals(18, analysis.getReadingCount());
    }

    @Test
    void testHighestValue() {
        analysis.parseAndAddCsvData(inputData);
        assertEquals(90.1, analysis.getHighestValue().orElse(0.0), 0.001);
    }

    @Test
    void testHighestValueEmptyDataSet() {
        assertTrue(analysis.getHighestValue().isEmpty());
    }

    @Test
    void testMaxReadingsDescription() {
        analysis.addData(new SensorData("S1", LocalDate.of(2026, 1, 1), 90.1));
        analysis.addData(new SensorData("S2", LocalDate.of(2026, 1, 2), 90.1));

        String description = analysis.getMaxReadingsDescription();
        assertTrue(description.contains("Sensor S1 op 2026-01-01: 90.1"));
        assertTrue(description.contains("Sensor S2 op 2026-01-02: 90.1"));
    }

    @Test
    void testAverageOnDate() {
        analysis.parseAndAddCsvData(inputData);
        Optional<Double> avg = analysis.getAverageValueOn(LocalDate.of(2026, 1, 1));
        assertTrue(avg.isPresent());
        assertEquals(20.3, avg.get(), 0.001);
    }

    @Test
    void testAverageOnDateEmtpyDataSet() {
        Optional<Double> avg = analysis.getAverageValueOn(LocalDate.of(2026, 1, 1));
        assertFalse(avg.isPresent());
    }

    @Test
    void testAverageOnDateNotInDataSet() {
        analysis.parseAndAddCsvData(inputData);
        Optional<Double> avg = analysis.getAverageValueOn(LocalDate.of(2028, 1, 1));
        assertFalse(avg.isPresent());
    }

    @Test
    void testGroupedBySensorEmptyDataSet() {
        analysis.parseAndAddCsvData(inputData);
        Map<String, List<Double>> grouped = analysis.getValuesGroupedBySensor();

        // Controleer of sensor S4 aanwezig is en het juiste aantal metingen bevat
        assertTrue(grouped.containsKey("S4"), "De map moet een entry bevatten voor sensor S4.");
        assertEquals(3, grouped.get("S4").size(), "Sensor S4 moet exact 3 metingen hebben.");

        // Controleer of een specifieke waarde aanwezig is in de lijst van S4
        assertTrue(grouped.get("S4").contains(88.2), "De metingen van S4 moeten de waarde 90.1 bevatten.");
        assertTrue(grouped.get("S4").contains(87.5), "De metingen van S4 moeten de waarde 90.1 bevatten.");
        assertTrue(grouped.get("S4").contains(90.1), "De metingen van S4 moeten de waarde 90.1 bevatten.");
    }

    @Test
    void testSensorReport() {
        analysis.parseAndAddCsvData(inputData);
        String report = analysis.getSensorReport();
        System.out.println(report);
        assertEquals("Sensor S3: -15.4, -99.9, -10.0\n" +
                "Sensor S4: 88.2, 87.5, 90.1\n" +
                "Sensor S5: 0.0, 5.5\n" +
                "Sensor S1: 22.5, 23.0, 21.9, 22.2\n" +
                "Sensor S2: 18.1, 19.5, 20.1, 19.8, 20.5, 12.3", report);
    }
}