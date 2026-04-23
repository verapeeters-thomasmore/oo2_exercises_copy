package be.thomasmore.oo2.test2i_OPL;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaintenanceTaskTest {

    @Test
    public void validation_correctValues() {
        new MaintenanceTask(1L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true);
        new MaintenanceTask(10000L, FactoryLocation.MACHINEROOM, "NGHTU", "Hele lange tekst", false);
    }

    @Test
    public void validation_taskIdTooLow() {
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTask(0L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true));
        assertThrows(IllegalArgumentException.class, () -> new MaintenanceTask(-1000L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true));
    }

    @Test
    public void equals_checksOnTaskIdOnly() {
        MaintenanceTask taskA = new MaintenanceTask(12345L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true);
        MaintenanceTask taskB = new MaintenanceTask(12345L, FactoryLocation.CHEMICALSTORAGE, "GHJYU", "zmreoigmzerig", false);
        MaintenanceTask taskC = new MaintenanceTask(12344L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true);
        assertEquals(taskA, taskB);
        assertNotEquals(taskA, taskC);
    }

    @Test
    public void hashCode_checksOnTaskIdOnly() {
        MaintenanceTask taskA = new MaintenanceTask(12345L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true);
        MaintenanceTask taskB = new MaintenanceTask(12345L, FactoryLocation.CHEMICALSTORAGE, "GHJYU", "zmreoigmzerig", false);
        MaintenanceTask taskC = new MaintenanceTask(12344L, FactoryLocation.ASSEMBLYLINE, "ABCDE", "12345", true);
        assertEquals(taskA.hashCode(), taskB.hashCode());
        assertNotEquals(taskA.hashCode(), taskC.hashCode());
    }

}