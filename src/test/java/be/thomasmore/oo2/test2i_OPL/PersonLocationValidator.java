package be.thomasmore.oo2.test2i_OPL;

public class PersonLocationValidator implements SafetyValidator<MaintenanceTask> {
    @Override
    public boolean isAllowed(MaintenanceTask item) {
        return switch (item.location()) {
            case KITCHEN, LOADINGDOCK, OFFICE -> true;
            case SERVERROOM -> personClearanceOver(item, 401);
            case MACHINEROOM, ASSEMBLYLINE -> personClearanceOver(item, 101);
            default -> personClearanceOver(item, 701);
        };
    }

    private boolean personClearanceOver(MaintenanceTask item, int requiredLevel) {
        int level = Integer.parseInt(item.personCode().substring(2));
        return level >= requiredLevel;
    }
}
