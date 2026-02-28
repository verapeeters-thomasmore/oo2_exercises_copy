package be.thomasmore.oo2.week4.enums;

public class Delivery {
    private String name;
    private String address;
    private DeliveryStatus deliveryStatus;

    public Delivery(String name, String address, String postcode, String gemeente, DeliveryStatus deliveryStatus) {
        this.name = name;
        this.address = address;
        this.deliveryStatus = deliveryStatus;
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
