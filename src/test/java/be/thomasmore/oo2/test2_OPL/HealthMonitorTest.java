package be.thomasmore.oo2.test2_OPL;

import org.junit.jupiter.api.Test;

import static be.thomasmore.oo2.test2_OPL.UrgencyLevel.*;
import static org.junit.jupiter.api.Assertions.*;

public class HealthMonitorTest {
    //Vraag 1
    @Test
    void testUrgencyLevelBehaviorPriorityCode() {
        assertEquals(0, UNKNOWN.getPriorityCode());
        assertEquals(10, STABLE.getPriorityCode());
        assertEquals(20, WARNING.getPriorityCode());
        assertEquals(30, CRITICAL.getPriorityCode());
        assertEquals(40, EMERGENCY.getPriorityCode());
    }

    //Vraag 1
    @Test
    void testUrgencyLevelBehaviorActionPlan() {
        assertEquals("Info niet bekend", UNKNOWN.getActionPlan());
        assertEquals("Reguliere controle", STABLE.getActionPlan());
        assertEquals("Verhoogde observatie", WARNING.getActionPlan());
        assertEquals("Onmiddellijke interventie vereist!", CRITICAL.getActionPlan());
        assertEquals("Onmiddellijke interventie vereist!", EMERGENCY.getActionPlan());
    }

    //Vraag 2
    @Test
    void testMedicalReadingValidation() {
        // Test of een correcte meting correct wordt aangemaakt
        MedicalReading reading = new MedicalReading("P001", 72, 36.8, "ICU", STABLE);
        assertEquals(36.8, reading.temperature());

        // Test of een te lage temperatuur (25.0) wordt geweigerd
        assertThrows(IllegalArgumentException.class, () -> {
            new MedicalReading("P002", 80, 25.0, "Emergency", CRITICAL);
        }, "Een temperatuur van 25.0 moet een IllegalArgumentException gooien.");

        // Test of een te hoge hartslag (300) wordt geweigerd
        assertThrows(IllegalArgumentException.class, () -> {
            new MedicalReading("P003", 300, 37.5, "Ward A", WARNING);
        }, "Een hartslag van 300 moet een IllegalArgumentException gooien.");
    }

    //Vraag 2
    @Test
    void testMedicalReadingIdentity() {
        //Gelijkheid op basis van patientId (ongeacht andere waarden)
        MedicalReading meting1 = new MedicalReading("P999", 70, 36.5, "Ward A", STABLE);
        MedicalReading meting2 = new MedicalReading("P999", 120, 39.5, "ICU", EMERGENCY);
        MedicalReading meting3 = new MedicalReading("P111", 100, 38.2, "ICU", WARNING);

        assertEquals(meting1, meting2, "Twee records met hetzelfde patientId moeten gelijk zijn.");
        assertNotEquals(meting1, meting3, "Twee records met verschillend patientId moeten niet gelijk zijn.");
    }

    //Vraag 3
    @Test
    void testHealthMonitorInitializationFromCsv() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");

        // er zitten 30 metingen in de monitor
        assertEquals(30, monitor.getSize(), "Er zouden exact 30 unieke, valide metingen moeten zijn.");

        //er komen nog meer tests of dit goed werkt na vraag 4 (findMedicalReading)
    }

    //Vraag 3
    @Test
    void testHealthMonitorInvalidInputTooManyEntries() {
        assertThrows(RuntimeException.class, () -> new HealthMonitor("test2/invalid_medical_readings_too_many.csv"));
    }

    //Vraag 3
    @Test
    void testHealthMonitorInvalidInputHeartRateNotANumber() {
        assertThrows(RuntimeException.class, () -> new HealthMonitor("test2/invalid_medical_readings_heartRate.csv"));
    }

    //Vraag 3
    @Test
    void testHealthMonitorInvalidInputTemperatureTooHigh() {
        assertThrows(RuntimeException.class, () -> new HealthMonitor("test2/invalid_medical_readings_temperature.csv"));
    }

    //Vraag 3
    @Test
    void testHealthMonitorInvalidInputUnexistingUrgencyLevel() {
        assertThrows(RuntimeException.class, () -> new HealthMonitor("test2/invalid_medical_readings_urgency.csv"));
    }

    //Vraag 3 en vraag 4
    @Test
    void testHealthMonitorInitializationFromCsvWithFindMedicalReading() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");

        // er zitten 30 metingen in de monitor
        assertEquals(30, monitor.getSize(), "Er zouden exact 30 unieke, valide metingen moeten zijn.");

        //er zit een meting voor patient P001 in de monitor
        assertTrue(monitor.findMedicalReading("P001").isPresent());

        //er zit een meting voor patient P017 in de monitor
        assertTrue(monitor.findMedicalReading("P017").isPresent());

        //er zit GEEN meting voor patient P999 in de monitor
        assertTrue(monitor.findMedicalReading("P999").isEmpty());
    }

    //Vraag 5
    @Test
    void testFeverValidator() {
        DataValidator<MedicalReading> validator = new FeverValidator();

        // Test een meting zonder koorts
        MedicalReading healthy = new MedicalReading("P001", 72, 36.5, "Ward A", STABLE);
        assertTrue(validator.isValid(healthy), "36.5 graden moet als valid (geen koorts) worden gezien.");

        // Test een meting met koorts
        MedicalReading fever = new MedicalReading("P002", 95, 39.2, "Ward B", WARNING);
        assertFalse(validator.isValid(fever), "39.2 graden mag niet als valid (koortsvrij) worden gezien.");

        // Test exact 38.0 (grenswaarde)
        MedicalReading border = new MedicalReading("P003", 80, 38.0, "Ward A", WARNING);
        assertFalse(validator.isValid(border), "Exact 38.0 graden is niet strikt lager dan 38.0 en is dus niet valid.");
    }

    //Vraag 6
    @Test
    void testEmergencyDetection() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");

        // Test positieve detectie (EMERGENCY aanwezig op Cardiology)
        assertTrue(monitor.hasEmergencyInWard("Cardiology"));

        // Test negatieve detectie (Geen EMERGENCY op Oncology)
        assertFalse(monitor.hasEmergencyInWard("Oncology"));

        // Test case-insensitivity
        assertTrue(monitor.hasEmergencyInWard("CARDIOLOGY"));
    }

    //Vraag 7
    @Test
    void testAverageHeartRateCalculation() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");

        // Test gemiddelde voor STABLE
        assertEquals(81.14, monitor.calculateAverageHeartRate(STABLE), 0.01);

        // Test gemiddelde voor CRITICAL
        assertEquals(106.25, monitor.calculateAverageHeartRate(CRITICAL), 0.01);

        // Test gemiddelde voor UNKNOWN
        assertEquals(0.0, monitor.calculateAverageHeartRate(UNKNOWN), 0.01);
    }

    @Test
    void testGenerateCt() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");
        monitor.printRecords();
    }

    //Vraag 3 en vraag 4
    @Test
    void testHealthMonitorInitializationFromCsvHardCoded() {
        HealthMonitor monitor = new HealthMonitor("test2/medical_readings.csv");
        monitor.initWithoutCsvFile();

        // er zitten 30 metingen in de monitor
        assertEquals(30, monitor.getSize(), "Er zouden exact 30 unieke, valide metingen moeten zijn.");

        //er zit een meting voor patient P001 in de monitor
        assertTrue(monitor.findMedicalReading("P001").isPresent());

        //er zit een meting voor patient P017 in de monitor
        assertTrue(monitor.findMedicalReading("P017").isPresent());

        //er zit GEEN meting voor patient P999 in de monitor
        assertTrue(monitor.findMedicalReading("P999").isEmpty());
    }
}
