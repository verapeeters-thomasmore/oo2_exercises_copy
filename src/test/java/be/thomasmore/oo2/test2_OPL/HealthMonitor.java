package be.thomasmore.oo2.test2_OPL;

import java.util.*;
import java.util.stream.Collectors;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class HealthMonitor {
    private final Set<MedicalReading> readings;

    public HealthMonitor(String csvFile) {
        readings = readAndMapCSV(csvFile, parts -> parseLineParts(parts))
                .stream()
                .collect(Collectors.toSet());
    }

    private MedicalReading parseLineParts(String[] parts) {
        if (parts.length != 5) throw new RuntimeException("file bevat foute lijn: " + parts.toString());
        return new MedicalReading(
                parts[0],
                Integer.parseInt(parts[1]),
                Double.parseDouble(parts[2]),
                parts[3],
                UrgencyLevel.valueOf(parts[4])
        );
    }

    public int getSize() {
        return readings.size();
    }

    public Optional<MedicalReading> addLine(String line) {
        try {
            MedicalReading medicalReading = parseLineParts(line.split(";"));
            readings.add(medicalReading);
            return Optional.of(medicalReading);
        } catch (Exception e) {
            return Optional.empty(); // Skip foutieve data
        }
    }

    public HealthMonitor(List<String> data) {
        readings = new HashSet<>();
        for (String line : data) {
            addLine(line).ifPresent(readings::add);
        }
    }

    public Set<MedicalReading> getReadings() {
        return Collections.unmodifiableSet(readings);
    }

    public boolean hasEmergencyInWard(String wardName) {
        return readings.stream()
                .anyMatch(r -> r.ward().equalsIgnoreCase(wardName)
                        && r.urgency() == UrgencyLevel.EMERGENCY);
    }

    public double calculateAverageHeartRate(UrgencyLevel filterLevel) {
        List<Integer> rates = readings.stream()
                .filter(r -> r.urgency() == filterLevel)
                .map(MedicalReading::heartRate)
                .toList();

        if (rates.isEmpty()) {
            return 0.0;
        }

        // Gebruik van reduce om de som te berekenen
        int totalHeartRate = rates.stream()
                .reduce(0, (a, b) -> a + b);

        return (double) totalHeartRate / rates.size();
    }
}
