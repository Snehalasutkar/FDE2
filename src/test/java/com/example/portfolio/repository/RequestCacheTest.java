package com.example.portfolio.repository;

import com.example.portfolio.dto.AttributionResponse;
import com.example.portfolio.enums.ProcessingStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class RequestCacheTest {

    private RequestCache requestCache;
    private AttributionResponse testResponse;

    @BeforeEach
    void setUp() {
        requestCache = new RequestCache();
        testResponse = new AttributionResponse(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );
    }

    @Test
    void testSaveAndGet() {
        requestCache.save("REQ001", testResponse);
        AttributionResponse retrieved = requestCache.get("REQ001");

        assertNotNull(retrieved);
        assertEquals("REQ001", retrieved.getRequestId());
        assertEquals("PORT001", retrieved.getPortfolioId());
        assertEquals(50.0, retrieved.getTotalContributionPct());
    }

    @Test
    void testContainsReturnsTrueForExistingKey() {
        requestCache.save("REQ001", testResponse);
        assertTrue(requestCache.contains("REQ001"));
    }

    @Test
    void testContainsReturnsFalseForNonExistingKey() {
        assertFalse(requestCache.contains("REQ999"));
    }

    @Test
    void testGetReturnsNullForNonExistingKey() {
        assertNull(requestCache.get("REQ999"));
    }

    @Test
    void testMultipleSave() {
        AttributionResponse response1 = new AttributionResponse(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        AttributionResponse response2 = new AttributionResponse(
                "REQ002",
                "PORT002",
                LocalDate.of(2026, 6, 28),
                60.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        requestCache.save("REQ001", response1);
        requestCache.save("REQ002", response2);

        assertTrue(requestCache.contains("REQ001"));
        assertTrue(requestCache.contains("REQ002"));
        assertEquals(50.0, requestCache.get("REQ001").getTotalContributionPct());
        assertEquals(60.0, requestCache.get("REQ002").getTotalContributionPct());
    }

    @Test
    void testSaveOverwritesPreviousValue() {
        AttributionResponse response1 = new AttributionResponse(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        AttributionResponse response2 = new AttributionResponse(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                75.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        requestCache.save("REQ001", response1);
        requestCache.save("REQ001", response2);

        assertEquals(75.0, requestCache.get("REQ001").getTotalContributionPct());
    }

    @Test
    void testClearRemovesAllEntries() {
        requestCache.save("REQ001", testResponse);
        assertTrue(requestCache.contains("REQ001"));

        requestCache.clear();

        assertFalse(requestCache.contains("REQ001"));
        assertNull(requestCache.get("REQ001"));
    }

    @Test
    void testClearWithMultipleEntries() {
        requestCache.save("REQ001", testResponse);
        requestCache.save("REQ002", testResponse);
        requestCache.save("REQ003", testResponse);

        assertTrue(requestCache.contains("REQ001"));
        assertTrue(requestCache.contains("REQ002"));
        assertTrue(requestCache.contains("REQ003"));

        requestCache.clear();

        assertFalse(requestCache.contains("REQ001"));
        assertFalse(requestCache.contains("REQ002"));
        assertFalse(requestCache.contains("REQ003"));
    }

    @Test
    void testCacheWithDifferentPortfolios() {
        AttributionResponse response1 = new AttributionResponse(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        AttributionResponse response2 = new AttributionResponse(
                "REQ002",
                "PORT002",
                LocalDate.of(2026, 6, 28),
                60.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        requestCache.save("REQ001", response1);
        requestCache.save("REQ002", response2);

        assertEquals("PORT001", requestCache.get("REQ001").getPortfolioId());
        assertEquals("PORT002", requestCache.get("REQ002").getPortfolioId());
    }

    @Test
    void testCacheIdempotence() {
        requestCache.save("REQ001", testResponse);
        AttributionResponse retrieved1 = requestCache.get("REQ001");
        AttributionResponse retrieved2 = requestCache.get("REQ001");

        assertEquals(retrieved1, retrieved2);
    }
}

