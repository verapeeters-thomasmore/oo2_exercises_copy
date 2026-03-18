package be.thomasmore.oo2.test2_OPL;

public enum UrgencyLevel {
    STABLE(10),
    WARNING(20),
    CRITICAL(30),
    EMERGENCY(40);

    private int priorityCode;

    UrgencyLevel(int priorityCode) {
        this.priorityCode = priorityCode;
    }

    public int getPriorityCode() {
        return priorityCode;
    }

    public String getActionPlan() {
        return switch (this) {
            case STABLE -> "Reguliere controle";
            case WARNING -> "Verhoogde observatie";
            case CRITICAL, EMERGENCY -> {
                System.out.println("status: " + this);
                yield "Onmiddellijke interventie vereist!";
            }
        };
    }
}
