package be.thomasmore.oo2.test2_OPL;

import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;

public class HealthMonitor {
    private final Map<String, MedicalReading> readings;

    public HealthMonitor(String csvFile) {
        readings = readAndMapCSV(csvFile, parts -> parseLineParts(parts))
                .stream()
                .collect(Collectors.toMap(reading -> reading.patientId(), reading -> reading));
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

    public Optional<MedicalReading> findMedicalReading(String patientid) {
        return Optional.ofNullable(readings.get(patientid));
    }

    public Optional<MedicalReading> addLine(String line) {
        try {
            MedicalReading medicalReading = parseLineParts(line.split(";"));
            readings.put(medicalReading.patientId(), medicalReading);
            return Optional.of(medicalReading);
        } catch (Exception e) {
            return Optional.empty(); // Skip foutieve data
        }
    }

    public boolean hasEmergencyInWard(String wardName) {
        return readings.values().stream()
                .anyMatch(r -> r.ward().equalsIgnoreCase(wardName)
                        && r.urgency() == UrgencyLevel.EMERGENCY);
    }

    public double calculateAverageHeartRate(UrgencyLevel filterLevel) {
        return readings.values().stream()
                .filter(r -> r.urgency() == filterLevel)
                .mapToInt(MedicalReading::heartRate)
                .average()
                .orElse(0.0);
    }
}
