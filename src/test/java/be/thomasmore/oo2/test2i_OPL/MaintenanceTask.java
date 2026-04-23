package be.thomasmore.oo2.test2i_OPL;

import java.util.Objects;

public record MaintenanceTask(Long taskId, FactoryLocation location, String personCode, String task, Boolean done) {
    public MaintenanceTask {
        if (taskId < 1) throw new IllegalArgumentException("taskId mag niet kleiner zijn dan 1");
        if (personCode == null || personCode.length() != 5) throw new IllegalArgumentException("Ongeldige personCode");
        if (task == null || task.length() < 5) throw new IllegalArgumentException("Ongeldige taakomschrijving");
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MaintenanceTask that)) return false;
        return Objects.equals(taskId, that.taskId);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(taskId);
    }

}
