package be.thomasmore.oo2.week6_OPL;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class SensorAnalysis {
    private final List<SensorData> readings = new ArrayList<>();

    public void addData(SensorData data) {
        readings.add(data);
    }

    public int getReadingCount() {
        return readings.size();
    }

    public void parseAndAddCsvData(List<String> lines) {
        lines.stream()
                .map((line) -> {
                    try {
                        String[] parts = line.split(";");
                        return new SensorData(parts[0], LocalDate.parse(parts[1]), Double.parseDouble(parts[2]));
                    } catch (Exception e) {
                        System.out.println("error parsing line " + line);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .forEach(this::addData);
    }

    public Optional<Double> getHighestValue() {
        return readings.stream()
                .map(SensorData::value)
                .max(Double::compare);
    }

    public String getMaxReadingsDescription() {
        Optional<Double> maxVal = getHighestValue();
        if (maxVal.isEmpty()) return "Geen gegevens";

        double max = maxVal.get();
        return readings.stream()
                .filter(d -> d.value() == max)
                .map(d -> String.format("Sensor %s op %s: %.1f", d.sensorId(), d.date(), d.value()))
                .collect(Collectors.joining("\n"));
    }

    public Optional<Double> getAverageValueOn(LocalDate date) {
        return readings.stream()
                .filter(d -> d.date().equals(date))
                .mapToDouble(SensorData::value)
                .average()
                .stream()
                .boxed()
                .findFirst();
    }

    public Map<String, List<Double>> getValuesGroupedBySensor() {
        return readings.stream()
                .collect(Collectors.groupingBy(
                        SensorData::sensorId,
                        Collectors.mapping(SensorData::value, Collectors.toList())
                ));
    }

    public String getSensorReport() {
        Map<String, List<Double>> grouped = getValuesGroupedBySensor();
        if (grouped.isEmpty()) return "Geen gegevens";

        return grouped.entrySet().stream()
                .map(entry -> String.format("Sensor %s: %s",
                        entry.getKey(),
                        entry.getValue().stream()
                                .map(String::valueOf)
                                .collect(Collectors.joining(", "))))
                .collect(Collectors.joining("\n"));
    }

    public List<SensorData> clearAndReturnData() {
        List<SensorData> copy = new ArrayList<>(readings);
        readings.clear();
        return copy;
    }
}