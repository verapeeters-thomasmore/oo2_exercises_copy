package be.thomasmore.oo2.test2_OPL;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static be.thomasmore.oo2.test2_OPL.UrgencyLevel.*;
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

    public boolean hasEmergencyInWard(String wardName) {
        return readings.values().stream()
                .anyMatch(r -> r.ward().equalsIgnoreCase(wardName)
                        && r.urgency() == EMERGENCY);
    }

    public double calculateAverageHeartRate(UrgencyLevel filterLevel) {
        return readings.values().stream()
                .filter(r -> r.urgency() == filterLevel)
                .mapToInt(MedicalReading::heartRate)
                .average()
                .orElse(0.0);
    }

    public void printRecords() {
        List<String> records = readings.values().stream()
                .map(r -> String.format("new MedicalReading(\"%s\", %d, %f, \"%s\", %s), ",
                        r.patientId(), r.heartRate(), r.temperature(), r.ward(), r.urgency()))
                .toList();
        records.forEach(System.out::println);
    }

    public void initWithoutCsvFile() {
        readings.clear();
        List<MedicalReading> values = List.of(new MedicalReading("P005", 140, 40.400000, "Neurology", CRITICAL),
                new MedicalReading("P027", 80, 39.300000, "Oncology", CRITICAL),
                new MedicalReading("P004", 78, 36.400000, "Pediatrics", STABLE),
                new MedicalReading("P026", 162, 40.600000, "Pediatrics", CRITICAL),
                new MedicalReading("P007", 100, 36.900000, "General", STABLE),
                new MedicalReading("P029", 84, 38.600000, "Emergency", EMERGENCY),
                new MedicalReading("P006", 125, 37.600000, "Pediatrics", WARNING),
                new MedicalReading("P028", 74, 36.500000, "Emergency", STABLE),
                new MedicalReading("P001", 139, 37.900000, "Oncology", WARNING),
                new MedicalReading("P023", 108, 39.300000, "General", EMERGENCY),
                new MedicalReading("P022", 136, 38.600000, "Neurology", WARNING),
                new MedicalReading("P003", 138, 39.500000, "General", CRITICAL),
                new MedicalReading("P025", 113, 40.600000, "Oncology", CRITICAL),
                new MedicalReading("P002", 98, 36.100000, "ICU", STABLE),
                new MedicalReading("P024", 71, 37.100000, "Pediatrics", STABLE),
                new MedicalReading("P009", 76, 36.100000, "Neurology", STABLE),
                new MedicalReading("P008", 138, 38.200000, "General", WARNING),
                new MedicalReading("P030", 71, 37.100000, "Emergency", STABLE),
                new MedicalReading("P010", 119, 39.000000, "General", CRITICAL),
                new MedicalReading("P016", 154, 40.800000, "Pediatrics", CRITICAL),
                new MedicalReading("P015", 48, 40.700000, "ICU", CRITICAL),
                new MedicalReading("P018", 122, 40.500000, "Pediatrics", EMERGENCY),
                new MedicalReading("P017", 54, 36.800000, "Cardiology", EMERGENCY),
                new MedicalReading("P012", 59, 39.300000, "ICU", CRITICAL),
                new MedicalReading("P011", 110, 37.600000, "Cardiology", WARNING),
                new MedicalReading("P014", 155, 40.600000, "Pediatrics", CRITICAL),
                new MedicalReading("P013", 160, 41.300000, "General", EMERGENCY),
                new MedicalReading("P019", 53, 40.800000, "General", CRITICAL),
                new MedicalReading("P021", 78, 40.600000, "Pediatrics", EMERGENCY),
                new MedicalReading("P020", 54, 40.200000, "Oncology", CRITICAL)
        );
        for (MedicalReading medicalReading : values) {
            readings.put(medicalReading.patientId(), medicalReading);
        }
    }
}
