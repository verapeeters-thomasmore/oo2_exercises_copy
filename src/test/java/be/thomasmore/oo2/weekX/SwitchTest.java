package be.thomasmore.oo2.weekX;

import be.thomasmore.oo2.week3.records.Point;
import be.thomasmore.oo2.week4.enums.DeliveryStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SwitchTest {
    @Test
    public void testSwitch() {
        // Example of a switch statement
        int day = 3;
        String dayName = findDayByNumber(day);

        // Assert the expected value
        assertEquals("Wednesday", dayName);
    }

    @Test
    public void testGetActivityByNumber() {
        // Example of a switch statement for activities
        int activityNumber = 6;
        String activity = getActivityByNumber(activityNumber);

        // Assert the expected value
        assertEquals("Work", activity);
    }

    @Test
    public void testPatternMatching() {
        // Example of pattern matching with switch
        Object obj = "Hello";
        String result = describeObject(obj);

        // Assert the expected value
        assertEquals("String: Hello", result);
    }

    public String describeObject(Object obj) {
        return switch (obj) {
            case String s -> "String: " + s;
            case Integer i -> "Integer: " + i;
            case Point p -> "Point: " + p;
            case DeliveryStatus ds -> "DeliveryStatus: " + ds;
            default -> "Unknown type";
        };
    }

    private String findDayByNumber(int day) {
        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> throw new IllegalArgumentException("Invalid day: " + day);
        };

        return dayName;
    }

    public String getActivityByNumber(int number) {
        String activity = "";

        switch (number) {
            case 1 -> activity = "Exercise";
            case 2 -> activity = "Eat";
            case 3 -> activity = "Sleep";
            case 4 -> activity = "Play";
            case 5 -> activity = "Study";
            case 6 -> activity = "Work";
            case 7 -> activity = "Relax";
            default -> {
                System.err.println("Invalid activity number: " + number);
                return "UNKNOWN";
            }
        }

        return activity;
    }


}
