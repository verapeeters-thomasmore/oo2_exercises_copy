package be.thomasmore.oo2.week4.enums;

public enum DeliveryStatusV3 {
    //V3: variabelen en constructor
    IN_PROGRESS(5),
    SHIPPED(3),
    DELIVERED(0),
    CANCELED(-1);

    private final int daysToDeliver;

    DeliveryStatusV3(int daysToDeliver) {
        this.daysToDeliver = daysToDeliver;
    }

    //aantal dagen tot levering
    public int getDeliveryTime() {
        return daysToDeliver;
    }
}
