package be.thomasmore.oo2.week6_OPL;

import java.time.LocalDate;

public record SensorData(String sensorId, LocalDate date, double value) {
    public SensorData {
        if (value < -100) {
            throw new IllegalArgumentException("Sensorwaarde te laag: " + value);
        }
    }
}