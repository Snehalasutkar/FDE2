package com.example.portfolio.service;

import com.example.portfolio.dto.GroupRequest;
import com.example.portfolio.enums.PricingMode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingServiceTest {

    private PricingService pricingService;

    @BeforeEach
    void setUp() {
        pricingService = new PricingService();
    }

    @Test
    void testGetReturnWithPrimaryPricing() {
        GroupRequest group = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        PricingService.PricingResult result = pricingService.getReturn(group);

        assertNotNull(result);
        assertEquals(12.5, result.returnPct());
        assertEquals(PricingMode.PRIMARY, result.pricingMode());
    }

    @Test
    void testGetReturnWithFallbackPricing() {
        GroupRequest group = new GroupRequest("Tech", 30.0, null, 10.0);
        PricingService.PricingResult result = pricingService.getReturn(group);

        assertNotNull(result);
        assertEquals(10.0, result.returnPct());
        assertEquals(PricingMode.FALLBACK_USED, result.pricingMode());
    }

    @Test
    void testGetReturnWithNoPricingAvailable() {
        GroupRequest group = new GroupRequest("Tech", 30.0, null, null);
        PricingService.PricingResult result = pricingService.getReturn(group);

        assertNotNull(result);
        assertNull(result.returnPct());
        assertNull(result.pricingMode());
    }

    @Test
    void testGetReturnPrimaryTakesPrecedence() {
        GroupRequest group = new GroupRequest("Tech", 30.0, 12.5, 10.0);
        PricingService.PricingResult result = pricingService.getReturn(group);

        assertEquals(12.5, result.returnPct());
        assertEquals(PricingMode.PRIMARY, result.pricingMode());
    }

    @Test
    void testGetReturnWithZeroReturnPct() {
        GroupRequest group = new GroupRequest("Tech", 30.0, 0.0, 10.0);
        PricingService.PricingResult result = pricingService.getReturn(group);

        assertEquals(0.0, result.returnPct());
        assertEquals(PricingMode.PRIMARY, result.pricingMode());
    }

    @Test
    void testGetReturnWithNegativeReturnPct() {
        GroupRequest group = new GroupRequest("Tech", 30.0, -5.0, 10.0);
        PricingService.PricingResult result = pricingService.getReturn(group);

        assertEquals(-5.0, result.returnPct());
        assertEquals(PricingMode.PRIMARY, result.pricingMode());
    }

    @Test
    void testPricingResultRecord() {
        PricingService.PricingResult result = new PricingService.PricingResult(15.5, PricingMode.PRIMARY);

        assertEquals(15.5, result.returnPct());
        assertEquals(PricingMode.PRIMARY, result.pricingMode());
    }

    @Test
    void testPricingResultRecordWithNull() {
        PricingService.PricingResult result = new PricingService.PricingResult(null, null);

        assertNull(result.returnPct());
        assertNull(result.pricingMode());
    }

    @Test
    void testPricingResultEquality() {
        PricingService.PricingResult result1 = new PricingService.PricingResult(15.5, PricingMode.PRIMARY);
        PricingService.PricingResult result2 = new PricingService.PricingResult(15.5, PricingMode.PRIMARY);

        assertEquals(result1, result2);
    }

    @Test
    void testPricingResultInequality() {
        PricingService.PricingResult result1 = new PricingService.PricingResult(15.5, PricingMode.PRIMARY);
        PricingService.PricingResult result2 = new PricingService.PricingResult(15.5, PricingMode.FALLBACK_USED);

        assertNotEquals(result1, result2);
    }
}

