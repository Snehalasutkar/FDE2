package com.example.portfolio.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingModeTest {

    @Test
    void testPricingModeValues() {
        assertEquals(2, PricingMode.values().length);
        assertArrayEquals(
                new PricingMode[]{PricingMode.PRIMARY, PricingMode.FALLBACK_USED},
                PricingMode.values()
        );
    }

    @Test
    void testPricingModeValueOf() {
        assertEquals(PricingMode.PRIMARY, PricingMode.valueOf("PRIMARY"));
        assertEquals(PricingMode.FALLBACK_USED, PricingMode.valueOf("FALLBACK_USED"));
    }

    @Test
    void testPricingModeInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> PricingMode.valueOf("INVALID"));
    }

    @Test
    void testPricingModeOrdinal() {
        assertEquals(0, PricingMode.PRIMARY.ordinal());
        assertEquals(1, PricingMode.FALLBACK_USED.ordinal());
    }

    @Test
    void testPricingModeName() {
        assertEquals("PRIMARY", PricingMode.PRIMARY.name());
        assertEquals("FALLBACK_USED", PricingMode.FALLBACK_USED.name());
    }
}

