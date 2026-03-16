package be.thomasmore.oo2.week6_OPL;

import org.junit.jupiter.api.Test;

import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TrafficLightTest {
    public String getNextAction(TrafficLight current) {
        return switch (current) {
            case RED -> "GO";         // Rood wordt Groen (actie GO)
            case GREEN -> "ATTENTION";  // Groen wordt Oranje (actie ATTENTION)
            case ORANGE -> "STOP";      // Oranje wordt Rood (actie STOP)
        };
    }

    public int getDurationInSeconds(TrafficLight color, LocalTime time) {
        // Een Switch Expression die waarden berekent op basis van meerdere factoren
        int result = switch (color) {
            case RED -> 60;
            case ORANGE -> 5;
            case GREEN -> {
                boolean isDaytime = time.isAfter(LocalTime.of(6, 59))
                        && time.isBefore(LocalTime.of(19, 0));
                yield isDaytime ? 45 : 20; // Gebruik van yield in een block
            }
            default -> throw new IllegalArgumentException("Onbekende kleur: " + color);
        };
        return result;
    }

    @Test
    void testTrafficLightSwitch() {
        assertEquals("GO", getNextAction(TrafficLight.RED));
        assertEquals("ATTENTION", getNextAction(TrafficLight.GREEN));
        assertEquals("STOP", getNextAction(TrafficLight.ORANGE));
    }

    @Test
    void testComplexTrafficLightLogic() {
        LocalTime morning = LocalTime.of(10, 0);
        LocalTime night = LocalTime.of(2, 0);

        // Test dag-logica
        assertEquals(45, getDurationInSeconds(TrafficLight.GREEN, morning));
        // Test nacht-logica
        assertEquals(20, getDurationInSeconds(TrafficLight.GREEN, night));
        // Test statische waarden
        assertEquals(60, getDurationInSeconds(TrafficLight.RED, morning));
        // GREEN inclusief 7:00
        assertEquals(45, getDurationInSeconds(TrafficLight.GREEN, LocalTime.of(7, 0)));
        // GREEN exclusief 19:00
        assertEquals(20, getDurationInSeconds(TrafficLight.GREEN, LocalTime.of(19, 0)));
    }
}