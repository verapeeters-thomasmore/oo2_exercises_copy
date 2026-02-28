package be.thomasmore.oo2.week4.enums;

public enum DeliveryStatusV2 {
    //V2: een functie getDeliveryTime
    IN_PROGRESS, SHIPPED, DELIVERED, CANCELED;

    //aantal dagen tot levering
    public int getDeliveryTime() {
        if (this == DeliveryStatusV2.IN_PROGRESS) {
            return 5;
        } else if (this == DeliveryStatusV2.SHIPPED) {
            return 3;
        } else if (this == DeliveryStatusV2.DELIVERED) {
            return 0;
        } else if (this == DeliveryStatusV2.CANCELED) {
            return -1;
        }
        throw new IllegalArgumentException("Unknown delivery status: " + this);
    }
}
