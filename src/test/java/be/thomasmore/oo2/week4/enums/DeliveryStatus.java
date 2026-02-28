package be.thomasmore.oo2.week4.enums;

public enum DeliveryStatus {
    IN_PROGRESS(5) {
        @Override
        public boolean canBeCanceled() {
            return true;
        }
    },
    SHIPPED(3),
    DELIVERED(0),
    CANCELED(-1);

    private final int daysToDeliver;

    DeliveryStatus(int daysToDeliver) {
        this.daysToDeliver = daysToDeliver;
    }

    public int getDeliveryTime() {
        return daysToDeliver;
    }

    public boolean canBeCanceled() {
        return false;
    }
}
