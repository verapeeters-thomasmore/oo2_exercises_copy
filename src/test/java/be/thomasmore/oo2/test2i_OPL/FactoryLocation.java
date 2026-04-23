package be.thomasmore.oo2.test2i_OPL;

public enum FactoryLocation {
    KITCHEN (15, "KIT"),
    SERVERROOM (10, "SRV"),
    MACHINEROOM (185, "MAC"),
    LOADINGDOCK (45, "LDC"),
    ASSEMBLYLINE (60, "ASM"),
    CHEMICALSTORAGE (120, "CHS"),
    OFFICE (12, "OFF"),
    LABORATORY (30, "LAB");

    private static final int AQI_SAFETY_THRESHOLD = 100;
    private final int averageAQI;
    private final String locationCode;

    FactoryLocation(int averageAQI, String locationCode) {
        this.averageAQI = averageAQI;
        this.locationCode = locationCode;
    }

    boolean isSafeWithoutMask() {
        return averageAQI < AQI_SAFETY_THRESHOLD;
    }

    static FactoryLocation findByRoomCode (String code) {
        for (FactoryLocation factoryLocation : values()) {
            if (factoryLocation.locationCode.equals(code)) return factoryLocation;
        }
        throw new IllegalArgumentException("Code " + code + " is not known");
    }
}
