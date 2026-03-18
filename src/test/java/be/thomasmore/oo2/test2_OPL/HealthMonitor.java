package be.thomasmore.oo2.test2_OPL;

import java.util.*;

public class HealthMonitor {
    private final Set<MedicalReading> readings = new HashSet<>();

    public HealthMonitor(List<String> data) {
        for (String line : data) {
            parseLine(line).ifPresent(readings::add);
        }
    }

    private Optional<MedicalReading> parseLine(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 5) return Optional.empty();

            return Optional.of(new MedicalReading(
                    parts[0],
                    Integer.parseInt(parts[1]),
                    Double.parseDouble(parts[2]),
                    parts[3],
                    UrgencyLevel.valueOf(parts[4])
            ));
        } catch (Exception e) {
            return Optional.empty(); // Skip foutieve data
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
