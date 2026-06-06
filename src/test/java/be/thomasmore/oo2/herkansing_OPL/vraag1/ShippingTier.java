package be.thomasmore.oo2.herkansing_OPL.vraag1;

public enum ShippingTier {
    STANDARD (15.0, "STD"),
    EXPRESS (35.0, "EXP"),
    OVERNIGHT (25.0, "OVR"),
    ECONOMY (10.0, "ECO");

    private final double basePrice;
    private final String trackingPrefix;

    ShippingTier(double basePrice, String trackingPrefix) {
        this.basePrice = basePrice;
        this.trackingPrefix = trackingPrefix;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getTrackingPrefix() {
        return trackingPrefix;
    }

    public static ShippingTier fromPrefix(String trackingPrefix) {
        for (ShippingTier tier : ShippingTier.values()) {
            if (tier.getTrackingPrefix().equals(trackingPrefix)) {
                return tier;
            }
        }
        throw new IllegalArgumentException("Invalid tracking prefix: " + trackingPrefix);
    }

    public String deliveryWindow(int distanceInKilometers) {
        return switch (this) {
            case ECONOMY -> "5-7 working days";
            case STANDARD -> "3-5 working days";
            default -> {
                if (distanceInKilometers < 200) {
                    yield "next day";
                } else {
                    yield "2 working days";
                }
            }
        };
    }
}
