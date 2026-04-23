package be.thomasmore.oo2.test2i_OPL;

import be.thomasmore.oo2.utilities.FileUtils;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class MaintenanceMonitor {
    private final Set<MaintenanceTask> maintenanceTasks = new HashSet<>();

    public MaintenanceMonitor(String csvFile) {
        maintenanceTasks.addAll(
                FileUtils.readAndMapCSV(csvFile, this::mapToMaintenanceTask));
    }

    public Set<MaintenanceTask> getMaintenanceTasks() {
        return Set.copyOf(maintenanceTasks);
    }

    public Optional<MaintenanceTask> findNextTaskFor(String personCode) {
        return maintenanceTasks.stream()
                .filter(task -> !task.done() && task.personCode().equals(personCode))
                .sorted(Comparator.comparingLong(MaintenanceTask::taskId))
                .findFirst();
    }

    public int findLowestClearanceLevelForLocation(FactoryLocation location) {
        return maintenanceTasks.stream()
                .filter(task -> task.location() == location)
                .mapToInt(task -> Integer.parseInt(task.personCode().substring(2)))
                .min().orElse(0);
    }

    private MaintenanceTask mapToMaintenanceTask(String[] line) {
        return new MaintenanceTask(
                Long.parseLong(line[0]),
                FactoryLocation.findByRoomCode(line[1]),
                line[2],
                line[3],
                mapToBoolean(line[4])
        );
    }

    private Boolean mapToBoolean(String yesNo) {
        return switch (yesNo) {
            case "YES" -> true;
            case "NO" -> false;
            default -> throw new IllegalArgumentException("Invalid value for done: " + yesNo);
        };
    }
}
