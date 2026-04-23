package be.thomasmore.oo2.test2i_OPL;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class MaintenanceMonitorTest {

//    public List<MaintenanceTask> getHardcodedMaintenanceTasks() {
//        return List.of(
//            new MaintenanceTask(1L, SERVERROOM, "PL092", "Replace failed cooling fan", true),
//            new MaintenanceTask(2L, MACHINEROOM, "BK103", "Oil change for compressor motor", false),
//            new MaintenanceTask(3L, ASSEMBLYLINE, "RW918", "Calibrate robotic arm", true),
//            new MaintenanceTask(4L, KITCHEN, "MT552", "Deep clean ventilation hood", true),
//            new MaintenanceTask(5L, OFFICE, "PL092", "Service AC unit", false),
//            new MaintenanceTask(6L, CHEMICALSTORAGE, "ZN021", "Check vessel pressure", true),
//            new MaintenanceTask(7L, LOADINGDOCK, "FD882", "Inspect safety lighting", true),
//            new MaintenanceTask(8L, LABORATORY, "PJ445", "Recalibrate centrifuge", false),
//            new MaintenanceTask(9L, SERVERROOM, "KS129", "Cable management audit", true),
//            new MaintenanceTask(10L, MACHINEROOM, "YT607", "Tighten drive belt", true),
//            new MaintenanceTask(11L, ASSEMBLYLINE, "DH492", "PLC diagnostic", false),
//            new MaintenanceTask(12L, KITCHEN, "OI331", "Check fridge coolant", true),
//            new MaintenanceTask(13L, LOADINGDOCK, "VX550", "Service dock leveler", false),
//            new MaintenanceTask(14L, CHEMICALSTORAGE, "PL092", "Verify eye-wash station", true),
//            new MaintenanceTask(15L, OFFICE, "PL092", "Test fire alarm", true),
//            new MaintenanceTask(16L, LABORATORY, "RE204", "Sterilize autoclave", true),
//            new MaintenanceTask(17L, ASSEMBLYLINE, "KB773", "Replace conveyor rollers", false),
//            new MaintenanceTask(18L, SERVERROOM, "MN512", "Update UPS firmware", true),
//            new MaintenanceTask(19L, MACHINEROOM, "OP884", "Lubricate hydraulic bearings", true),
//            new MaintenanceTask(20L, KITCHEN, "PL092", "Inspect industrial oven seals", false)
//            );
//    }

    @Test
    public void parseFile() {
        MaintenanceMonitor monitor = new MaintenanceMonitor("test2i/maintenancelist.csv");
        Set<MaintenanceTask> maintenanceTasks = monitor.getMaintenanceTasks();
        assertEquals(20, maintenanceTasks.size());
        List<MaintenanceTask> list = maintenanceTasks.stream().filter(l -> l.taskId() == 14L).toList();
        assertEquals(1, list.size());
        assertEquals(FactoryLocation.CHEMICALSTORAGE, list.getFirst().location());
        assertEquals("PL092", list.getFirst().personCode());
        assertEquals("Verify eye-wash station", list.getFirst().task());
        assertTrue(list.getFirst().done());
    }

    @Test
    void findNextTaskFor() {
        MaintenanceMonitor monitor = new MaintenanceMonitor("test2i/maintenancelist.csv");
        Optional<MaintenanceTask> firstTodoForPL092 = monitor.findNextTaskFor("PL092");
        assertFalse(firstTodoForPL092.isEmpty());
        assertEquals(5L, firstTodoForPL092.get().taskId());
    }

    @Test
    void findNextTaskFor_NoUnfinishedTasksForPerson() {
        MaintenanceMonitor monitor = new MaintenanceMonitor("test2i/maintenancelist.csv");
        Optional<MaintenanceTask> firstTodoForPL092 = monitor.findNextTaskFor("OP884");
        assertTrue(firstTodoForPL092.isEmpty());
    }

    @Test
    void findNextTaskFor_PersonNotFound() {
        MaintenanceMonitor monitor = new MaintenanceMonitor("test2i/maintenancelist.csv");
        Optional<MaintenanceTask> firstTodoForPL092 = monitor.findNextTaskFor("AB123");
        assertTrue(firstTodoForPL092.isEmpty());
    }

    @Test
    void findLowestClearanceLevelForLocation() {
        MaintenanceMonitor monitor = new MaintenanceMonitor("test2i/maintenancelist.csv");
        assertEquals(92, monitor.findLowestClearanceLevelForLocation(FactoryLocation.KITCHEN));
        assertEquals(92, monitor.findLowestClearanceLevelForLocation(FactoryLocation.SERVERROOM));
        assertEquals(103, monitor.findLowestClearanceLevelForLocation(FactoryLocation.MACHINEROOM));
        assertEquals(550, monitor.findLowestClearanceLevelForLocation(FactoryLocation.LOADINGDOCK));
        assertEquals(492, monitor.findLowestClearanceLevelForLocation(FactoryLocation.ASSEMBLYLINE));
        assertEquals(21, monitor.findLowestClearanceLevelForLocation(FactoryLocation.CHEMICALSTORAGE));
        assertEquals(92, monitor.findLowestClearanceLevelForLocation(FactoryLocation.OFFICE));
        assertEquals(204, monitor.findLowestClearanceLevelForLocation(FactoryLocation.LABORATORY));
    }
}