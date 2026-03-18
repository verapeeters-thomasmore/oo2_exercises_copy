package be.thomasmore.oo2.test2_OPL;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
