package be.thomasmore.oo2.herkansing_OPL.vraag6;

import be.thomasmore.oo2.utilities.FileUtils;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RainDataProcessor {
    public List<LocalDate> getRainyWeekDays(String csvInput, String targetProvinceCode) {
        return FileUtils.readAndMapCSV(csvInput, this::mapToRainData)
                .stream()
                .filter(rainData -> rainData.provinceCode().equals(targetProvinceCode))
                .filter(rainData -> rainData.date().getDayOfWeek().getValue() <= 5)
                .filter(this::isRainyDay)
                .map(RainData::date)
                .toList();
    }

    private boolean isRainyDay(RainData rainData) {
        double sum = rainData.readings().stream().mapToDouble(Double::doubleValue).sum();
        double countRainyHours = rainData.readings().stream().filter(value -> value > 0).count();
        return sum > 0.5 || countRainyHours > 5;
    }

    private RainData mapToRainData(String[] values) {
        return new RainData(
                LocalDate.parse(values[0]),
                values[1],
                mapToReadingsList(values)
        );
    }

    private List<Double> mapToReadingsList(String[] values) {
        List<Double> readings = new ArrayList<>();
        for (int i = 2; i < values.length; i++) {
            readings.add(Double.parseDouble(values[i]));
        }
        return readings;
    }
}
