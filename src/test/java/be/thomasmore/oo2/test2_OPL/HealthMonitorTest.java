package be.thomasmore.oo2.test2_OPL;

import be.thomasmore.oo2.week2_OPL.Person;
import org.junit.jupiter.api.Test;

import java.util.List;

import static be.thomasmore.oo2.test2_OPL.UrgencyLevel.EMERGENCY;
import static be.thomasmore.oo2.test2_OPL.UrgencyLevel.STABLE;
import static be.thomasmore.oo2.utilities.FileUtils.readAndMapCSV;
import static org.junit.jupiter.api.Assertions.*;

public class HealthMonitorTest {
    //Vraag 1
    @Test
    void testUrgencyLevelBehaviorPriorityCode() {
        assertEquals(10, UrgencyLevel.STABLE.getPriorityCode());
        assertEquals(20, UrgencyLevel.WARNING.getPriorityCode());
        assertEquals(30, UrgencyLevel.CRITICAL.getPriorityCode());
        assertEquals(40, EMERGENCY.getPriorityCode());
    }

    //Vraag 1
    @Test
    void testUrgencyLevelBehaviorActionPlan() {
        assertEquals("Reguliere controle", UrgencyLevel.STABLE.getActionPlan());
        assertEquals("Verhoogde observatie", UrgencyLevel.WARNING.getActionPlan());
        assertEquals("Onmiddellijke interventie vereist!", UrgencyLevel.CRITICAL.getActionPlan());
        assertEquals("Onmiddellijke interventie vereist!", EMERGENCY.getActionPlan());
    }

    //Vraag 2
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

    //Vraag 2
    @Test
    void testMedicalReadingIdentity() {
        //Gelijkheid op basis van patientId (ongeacht andere waarden)
        MedicalReading meting1 = new MedicalReading("P999", 70, 36.5, "Ward A", UrgencyLevel.STABLE);
        MedicalReading meting2 = new MedicalReading("P999", 120, 39.5, "ICU", EMERGENCY);
        MedicalReading meting3 = new MedicalReading("P111", 100, 38.2, "ICU", UrgencyLevel.WARNING);

        assertEquals(meting1, meting2, "Twee records met hetzelfde patientId moeten gelijk zijn.");
        assertNotEquals(meting1, meting3, "Twee records met verschillend patientId moeten niet gelijk zijn.");
    }

    //Vraag 3
    @Test
    void testHealthMonitorInitializationFromCsv() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");

        // Controleer of er exact 2 valide en unieke metingen in de set zitten
        assertEquals(29, monitor.getSize(), "Er zouden exact 29 unieke, valide metingen moeten zijn.");
        //er zit een meting voor patient P017 in de monitor
        assertTrue(monitor.getReadings().contains(new MedicalReading("P017", 54, 36.8, "Cardiology", EMERGENCY)));
    }

    //Vraag 4
    @Test
    void testHealthMonitorAddLine() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");

        //voor we iets doen zitten er 29 metingen in de monitor
        assertEquals(29, monitor.getSize());
        assertFalse(monitor.getReadings().contains(new MedicalReading("P001", 100, 30, "", STABLE)));

        monitor.addLine("P001;75;36.5;Ward A;STABLE");

        // Controleer of er exact 2 valide en unieke metingen in de set zitten
        assertEquals(30, monitor.getSize());
        assertTrue(monitor.getReadings().contains(new MedicalReading("P001", 100, 30, "", STABLE)));
    }

    //Vraag XXX
    @Test
    void testFeverValidator() {
        DataValidator<MedicalReading> validator = new FeverValidator();

        // Test een meting zonder koorts
        MedicalReading healthy = new MedicalReading("P001", 72, 36.5, "Ward A", UrgencyLevel.STABLE);
        assertTrue(validator.isValid(healthy), "36.5 graden moet als valid (geen koorts) worden gezien.");

        // Test een meting met koorts
        MedicalReading fever = new MedicalReading("P002", 95, 39.2, "Ward B", UrgencyLevel.WARNING);
        assertFalse(validator.isValid(fever), "39.2 graden mag niet als valid (koortsvrij) worden gezien.");

        // Test exact 38.0 (grenswaarde)
        MedicalReading border = new MedicalReading("P003", 80, 38.0, "Ward A", UrgencyLevel.WARNING);
        assertFalse(validator.isValid(border), "Exact 38.0 graden is niet strikt lager dan 38.0 en is dus niet valid.");
    }

    //Vraag 5
    @Test
    void testEmergencyDetection() {
        List<String> data = List.of(
                "P001;70;36.5;ICU;EMERGENCY",
                "P002;80;37.0;ICU;STABLE",
                "P003;90;38.5;Cardiology;WARNING"
        );
        HealthMonitor monitor = new HealthMonitor(data);

        // Test positieve detectie (EMERGENCY aanwezig op ICU)
        assertTrue(monitor.hasEmergencyInWard("ICU"), "Er zou een emergency op de ICU moeten zijn.");

        // Test negatieve detectie (Geen EMERGENCY op Cardiology)
        assertFalse(monitor.hasEmergencyInWard("Cardiology"), "Er zou geen emergency op Cardiology mogen zijn.");

        // Test case-insensitivity
        assertTrue(monitor.hasEmergencyInWard("icu"), "De check moet hoofdletterongevoelig zijn.");
    }

    @Test
    void testAverageHeartRateCalculation() {
        List<String> data = List.of(
                "P001;60;36.5;Ward A;STABLE",
                "P002;80;36.8;Ward A;STABLE",
                "P003;120;38.5;ICU;CRITICAL"
        );
        HealthMonitor monitor = new HealthMonitor(data);

        // Test gemiddelde voor STABLE ( (60 + 80) / 2 = 70.0 )
        assertEquals(70.0, monitor.calculateAverageHeartRate(UrgencyLevel.STABLE), 0.01);

        // Test gemiddelde voor CRITICAL (Enkel 120 / 1 = 120.0)
        assertEquals(120.0, monitor.calculateAverageHeartRate(UrgencyLevel.CRITICAL), 0.01);

        // Test voor een niveau zonder data
        assertEquals(0.0, monitor.calculateAverageHeartRate(EMERGENCY), 0.01);
    }
}
