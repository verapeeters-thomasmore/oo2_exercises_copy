package be.thomasmore.oo2.week4.enums;

public enum DeliveryStatusV4 {
    //V4: overrides
    IN_PROGRESS(5) {
        @Override
        public boolean canBeCancelled() {
            return true;
        }
    },
    SHIPPED(3),
    DELIVERED(0),
    CANCELED(-1);

    private final int daysToDeliver;

    DeliveryStatusV4(int daysToDeliver) {
        this.daysToDeliver = daysToDeliver;
    }

    //aantal dagen tot levering
    public int getDeliveryTime() {
        return daysToDeliver;
    }

    public boolean canBeCancelled() {
        return false;
    }
}
