package be.thomasmore.oo2.herkansing.vraag1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ShippingTierTest {
/*
    @Test
    void enumContainsAllTiers() {
        assertEquals(4, ShippingTier.values().length);
    }

    // --- getBasePrice ---

    @Test
    void getBasePrice_returnsCorrectPrice() {
        assertEquals(15.0, ShippingTier.STANDARD.getBasePrice());
        assertEquals(35.0, ShippingTier.EXPRESS.getBasePrice());
        assertEquals(25.0, ShippingTier.OVERNIGHT.getBasePrice());
        assertEquals(10.0, ShippingTier.ECONOMY.getBasePrice());
    }

    // --- getTrackingPrefix ---

    @Test
    void getTrackingPrefix_returnsCorrectPrefix() {
        assertEquals("STD", ShippingTier.STANDARD.getTrackingPrefix());
        assertEquals("EXP", ShippingTier.EXPRESS.getTrackingPrefix());
        assertEquals("OVR", ShippingTier.OVERNIGHT.getTrackingPrefix());
        assertEquals("ECO", ShippingTier.ECONOMY.getTrackingPrefix());
    }

    // --- fromPrefix ---

    @Test
    void fromPrefix_validPrefix_returnsCorrectTier() {
        assertEquals(ShippingTier.STANDARD,  ShippingTier.fromPrefix("STD"));
        assertEquals(ShippingTier.EXPRESS,   ShippingTier.fromPrefix("EXP"));
        assertEquals(ShippingTier.OVERNIGHT, ShippingTier.fromPrefix("OVR"));
        assertEquals(ShippingTier.ECONOMY,   ShippingTier.fromPrefix("ECO"));
    }

    @Test
    void fromPrefix_invalidPrefix_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ShippingTier.fromPrefix("XXX"));
        assertThrows(IllegalArgumentException.class, () -> ShippingTier.fromPrefix(""));
        // Enum name is not a valid tracking prefix
        assertThrows(IllegalArgumentException.class, () -> ShippingTier.fromPrefix("STANDARD"));
    }

    // --- deliveryWindow ---

    @Test
    void deliveryWindow_economy_alwaysFiveToSevenDays() {
        assertEquals("5-7 working days", ShippingTier.ECONOMY.deliveryWindow(0));
        assertEquals("5-7 working days", ShippingTier.ECONOMY.deliveryWindow(199));
        assertEquals("5-7 working days", ShippingTier.ECONOMY.deliveryWindow(200));
        assertEquals("5-7 working days", ShippingTier.ECONOMY.deliveryWindow(1000));
    }

    @Test
    void deliveryWindow_standard_alwaysThreeToFiveDays() {
        assertEquals("3-5 working days", ShippingTier.STANDARD.deliveryWindow(0));
        assertEquals("3-5 working days", ShippingTier.STANDARD.deliveryWindow(199));
        assertEquals("3-5 working days", ShippingTier.STANDARD.deliveryWindow(200));
        assertEquals("3-5 working days", ShippingTier.STANDARD.deliveryWindow(1000));
    }

    @Test
    void deliveryWindow_expressUnder200km_nextDay() {
        assertEquals("next day", ShippingTier.EXPRESS.deliveryWindow(0));
        assertEquals("next day", ShippingTier.EXPRESS.deliveryWindow(100));
        assertEquals("next day", ShippingTier.EXPRESS.deliveryWindow(199));
    }

    @Test
    void deliveryWindow_express200kmOrMore_twoWorkingDays() {
        assertEquals("2 working days", ShippingTier.EXPRESS.deliveryWindow(200));
        assertEquals("2 working days", ShippingTier.EXPRESS.deliveryWindow(500));
    }

    @Test
    void deliveryWindow_overnightUnder200km_nextDay() {
        assertEquals("next day", ShippingTier.OVERNIGHT.deliveryWindow(0));
        assertEquals("next day", ShippingTier.OVERNIGHT.deliveryWindow(199));
    }

    @Test
    void deliveryWindow_overnight200kmOrMore_twoWorkingDays() {
        assertEquals("2 working days", ShippingTier.OVERNIGHT.deliveryWindow(200));
        assertEquals("2 working days", ShippingTier.OVERNIGHT.deliveryWindow(1000));
    }

 */
}
