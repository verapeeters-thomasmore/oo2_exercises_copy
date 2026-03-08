package be.thomasmore.oo2.week5;

import be.thomasmore.oo2.week3.records.Point;
import be.thomasmore.oo2.week4.enums.DeliveryStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SwitchTest {
    @Test
    public void testSwitchOldStyle() {
        // Example of a switch statement old style
        // Assert the expected value
        assertEquals("Monday", findDayByNumberOldStyle(1));
        assertEquals("Wednesday", findDayByNumberOldStyle(3));
        assertEquals("Friday", findDayByNumberOldStyle(5));
        assertThrows(IllegalArgumentException.class, () -> findDayByNumberOldStyle(-1));
        assertThrows(IllegalArgumentException.class, () -> findDayByNumberOldStyle(55));
    }

    @Test
    public void testSwitchSkippingBreaks() {
        // Example of a switch statement where you don't have a break for each case

        // Assert the expected value
        assertEquals("Study", getActivityByNumberSkippingBreaks(1));
        assertEquals("Study", getActivityByNumberSkippingBreaks(3));
        assertEquals("Study", getActivityByNumberSkippingBreaks(4));
        assertEquals("Work", getActivityByNumberSkippingBreaks(6));
        assertEquals("Relax", getActivityByNumberSkippingBreaks(7));
        assertEquals("UNKNOWN", getActivityByNumberSkippingBreaks(11));
        assertEquals("UNKNOWN", getActivityByNumberSkippingBreaks(-55));
    }

    @Test
    public void testSwitchSkippingBreaksShorter() {
        // Example of a switch statement where you don't have a break for each case

        // Assert the expected value
        assertEquals("Study", getActivityByNumberSkippingBreaksShorter(1));
        assertEquals("Study", getActivityByNumberSkippingBreaksShorter(3));
        assertEquals("Study", getActivityByNumberSkippingBreaksShorter(4));
        assertEquals("Work", getActivityByNumberSkippingBreaksShorter(6));
        assertEquals("Relax", getActivityByNumberSkippingBreaksShorter(7));
        assertEquals("UNKNOWN", getActivityByNumberSkippingBreaksShorter(11));
        assertEquals("UNKNOWN", getActivityByNumberSkippingBreaksShorter(-55));
    }

    @Test
    public void testSwitchWithLambda() {
        // Example of a switch statement where you don't have a break for each case

        // Assert the expected value
        assertEquals("Study", getActivityByNumberWithLambdas(1));
        assertEquals("Study", getActivityByNumberWithLambdas(3));
        assertEquals("Study", getActivityByNumberWithLambdas(4));
        assertEquals("Work", getActivityByNumberWithLambdas(6));
        assertEquals("Relax", getActivityByNumberWithLambdas(7));
        assertEquals("UNKNOWN", getActivityByNumberWithLambdas(11));
        assertEquals("UNKNOWN", getActivityByNumberWithLambdas(-55));
    }

    @Test
    public void testSwitchExpression() {
        // Example of a Switch Expression
        // Assert the expected value
        assertEquals("Monday", findDayByNumberSwitchExpression(1));
        assertEquals("Wednesday", findDayByNumberSwitchExpression(3));
        assertEquals("Friday", findDayByNumberSwitchExpression(5));
        assertThrows(IllegalArgumentException.class, () -> findDayByNumberSwitchExpression(-1));
        assertThrows(IllegalArgumentException.class, () -> findDayByNumberSwitchExpression(55));

    }

    @Test
    public void testSwitchExpressionWithYield() {
        // Example of a switch statement where you don't have a break for each case

        // Assert the expected value
        assertEquals("Study", getActivityByNumberSwitchExpressionWithYield(1, 15));
        assertEquals("Study", getActivityByNumberSwitchExpressionWithYield(3, 15));
        assertEquals("Study", getActivityByNumberSwitchExpressionWithYield(4, 15));
        assertEquals("Work", getActivityByNumberSwitchExpressionWithYield(6, 15));
        assertEquals("Party", getActivityByNumberSwitchExpressionWithYield(6, 20));
        assertEquals("Relax", getActivityByNumberSwitchExpressionWithYield(7, 15));
        assertEquals("UNKNOWN", getActivityByNumberSwitchExpressionWithYield(11, 15));
        assertEquals("UNKNOWN", getActivityByNumberSwitchExpressionWithYield(-55, 15));
    }


    @Test
    public void testPatternMatching() {
        // Example of pattern matching with switch

        // Assert the expected value
        assertEquals("String: Hello", describeObject("Hello"));
        assertEquals("Integer: 1", describeObject(1));
        assertEquals("Point: Point[x=10, y=20]" , describeObject(new Point(10, 20)));
    }

    //-----------------------------------------------------------------------------

    private String findDayByNumberOldStyle(int day) {
        String dayName;
        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                throw new IllegalArgumentException("Invalid day: " + day);
        }

        return dayName;
    }

    public String getActivityByNumberSkippingBreaks(int number) {
        String activity = "UNKNOWN";

        switch (number) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                activity = "Study";
                break;
            case 6:
                activity = "Work";
                break;
            case 7:
                activity = "Relax";
                break;
        }
        return activity;
    }

    public String getActivityByNumberSkippingBreaksShorter(int number) {
        switch (number) {
            case 1, 2, 3, 4, 5:
                return "Study";
            case 6:
                return "Work";
            case 7:
                return "Relax";
        }
        return "UNKNOWN";
    }

    public String getActivityByNumberWithLambdas(int number) {
        String activity = "";
        switch (number) {
            case 1, 2, 3, 4, 5 -> activity = "Study";
            case 6 -> activity = "Work";
            case 7 -> activity = "Relax";
            default -> {
                System.err.println("Invalid activity number: " + number);
                return "UNKNOWN";
            }
        }
        ;
        return activity;
    }

    private String findDayByNumberSwitchExpression(int day) {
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

    public String getActivityByNumberSwitchExpressionWithYield(int number, int hourOfDay) {
        return switch (number) {
            case 1, 2, 3, 4, 5 -> "Study";
            case 6 -> {
                if (hourOfDay < 18)
                    yield "Work";
                else
                    yield "Party";
            }
            case 7 -> "Relax";
            default -> "UNKNOWN";
        };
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


}
