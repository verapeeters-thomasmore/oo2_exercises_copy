package be.thomasmore.oo2.test2_OPL;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class HealthMonitorTest {
    @Test
    void testUrgencyLevelBehaviorPriorityCode() {
        assertEquals(10, UrgencyLevel.STABLE.getPriorityCode());
        assertEquals(20, UrgencyLevel.WARNING.getPriorityCode());
        assertEquals(30, UrgencyLevel.CRITICAL.getPriorityCode());
        assertEquals(40, UrgencyLevel.EMERGENCY.getPriorityCode());
    }

    @Test
    void testUrgencyLevelBehaviorActionPlan() {
        assertEquals("Reguliere controle", UrgencyLevel.STABLE.getActionPlan());
        assertEquals("Verhoogde observatie", UrgencyLevel.WARNING.getActionPlan());
        assertEquals("Onmiddellijke interventie vereist!", UrgencyLevel.CRITICAL.getActionPlan());
        assertEquals("Onmiddellijke interventie vereist!", UrgencyLevel.EMERGENCY.getActionPlan());
    }
    @Test
    void testMedicalReadingValidation() {
        // Test of een correcte meting correct wordt aangemaakt
        MedicalReading reading = new MedicalReading("P001", 72, 36.8, "ICU", UrgencyLevel.STABLE);
        assertEquals(36.8, reading.temperature());

        // Test of een te lage temperatuur (25.0) wordt geweigerd
        assertThrows(IllegalArgumentException.class, () -> {
            new MedicalReading("P002", 80, 25.0, "Emergency", UrgencyLevel.CRITICAL);
        }, "Een temperatuur van 25.0 moet een IllegalArgumentException gooien.");

        // Test of een te hoge hartslag (300) wordt geweigerd
        assertThrows(IllegalArgumentException.class, () -> {
            new MedicalReading("P003", 300, 37.5, "Ward A", UrgencyLevel.WARNING);
        }, "Een hartslag van 300 moet een IllegalArgumentException gooien.");
    }
}
