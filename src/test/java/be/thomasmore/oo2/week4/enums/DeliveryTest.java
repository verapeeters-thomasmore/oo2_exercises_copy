package be.thomasmore.oo2.week4.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryTest {
    @Test
    public void testDelivery() {
        Delivery delivery = new Delivery("Tom", "Nieuwstraat 21", "2800", "Mechelen", DeliveryStatus.IN_PROGRESS);
        assertEquals(DeliveryStatus.IN_PROGRESS, delivery.getDeliveryStatus());
    }
}
