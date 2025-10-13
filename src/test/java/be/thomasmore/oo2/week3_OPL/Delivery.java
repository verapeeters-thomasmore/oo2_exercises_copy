package be.thomasmore.oo2.week3_OPL;

public class Delivery {
    private String name;
    private String address;
    private DeliveryStatus deliveryStatus;

    public Delivery(String name, String address, String postcode, String gemeente, DeliveryStatus deliveryStatus) {
        this.name = name;
        this.address = address;
        this.deliveryStatus = deliveryStatus;

        System.out.println(DeliveryStatus.IN_PROGRESS.canBeCanceled());
        System.out.println(DeliveryStatus.DELIVERED.canBeCanceled());
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public DeliveryStatus getDeliveryStatus() {
        return deliveryStatus;
    }
}
