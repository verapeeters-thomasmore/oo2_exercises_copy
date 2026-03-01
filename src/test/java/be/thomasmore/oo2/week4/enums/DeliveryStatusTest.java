package be.thomasmore.oo2.week4.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DeliveryStatusTest {

    @Test
    public void deliveryStatusV1Test() {
//        DeliveryStatus newDeliveryStatus = new DeliveryStatus(); //compiler error!
        //enum from file DeliveryStatus.java:
        DeliveryStatusV1 deliveryStatus = DeliveryStatusV1.SHIPPED;
        DeliveryStatusV1 deliveryStatus2 = DeliveryStatusV1.DELIVERED;

        if (deliveryStatus == DeliveryStatusV1.DELIVERED) {
            System.out.println("The order was already delivered");
        }

        assertEquals(DeliveryStatusV1.SHIPPED, deliveryStatus);
        assertEquals("SHIPPED", deliveryStatus.toString());
        assertEquals(DeliveryStatusV1.DELIVERED, deliveryStatus2);
        assertNotEquals(DeliveryStatusV1.IN_PROGRESS, deliveryStatus);
        assertNotEquals(deliveryStatus, deliveryStatus2);
    }

    @Test
    public void deliveryStatusV2Test() {
        //enum from file DeliveryStatusV2.java:
        DeliveryStatusV2 deliveryStatus = DeliveryStatusV2.SHIPPED;
        DeliveryStatusV2 deliveryStatus2 = DeliveryStatusV2.DELIVERED;

        assertEquals(3, deliveryStatus.getDeliveryTime());
        assertEquals(0, deliveryStatus2.getDeliveryTime());
    }

    @Test
    public void deliveryStatusV3Test() {
        //enum from file DeliveryStatusV3.java:
        DeliveryStatusV3 deliveryStatus = DeliveryStatusV3.SHIPPED;
        DeliveryStatusV3 deliveryStatus2 = DeliveryStatusV3.DELIVERED;

        assertEquals(3, deliveryStatus.getDeliveryTime());
        assertEquals(0, deliveryStatus2.getDeliveryTime());
    }

    @Test
    public void deliveryStatusV4Test() {
        //enum from file DeliveryStatusV4.java:
        DeliveryStatusV4 deliveryStatus = DeliveryStatusV4.SHIPPED;
        DeliveryStatusV4 deliveryStatus2 = DeliveryStatusV4.DELIVERED;
        DeliveryStatusV4 deliveryStatus3 = DeliveryStatusV4.IN_PROGRESS;

        assertEquals(false, deliveryStatus.canBeCancelled());
        assertEquals(false, deliveryStatus2.canBeCancelled());
        assertEquals(true, deliveryStatus3.canBeCancelled());
    }
}
