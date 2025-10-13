package be.thomasmore.oo2.week3;

public enum DeliveryStatus {
    IN_PROGRESS,
    SHIPPED,
    DELIVERED,
    CANCELED;

    public int getDeliveryTime() {
        if (this == DeliveryStatus.IN_PROGRESS) {
            return 5;
        } else if (this == DeliveryStatus.SHIPPED) {
            return 3;
        } else if (this == DeliveryStatus.DELIVERED) {
            return 0;
        } else if (this == DeliveryStatus.CANCELED) {
            return -1;
        }
        throw new IllegalArgumentException("Unknown delivery status: " + this);
    }
}
