package com.example.portfolio.dto;

import com.example.portfolio.enums.ProcessingStatus;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AttributionResponseTest {

    @Test
    void testAttributionResponseConstructorWithAllFields() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupContribution> contributions = new ArrayList<>();
        contributions.add(new GroupContribution("Tech", 25.5, com.example.portfolio.enums.PricingMode.PRIMARY));
        List<String> warnings = new ArrayList<>();
        Instant now = Instant.now();

        AttributionResponse response = new AttributionResponse(
                "REQ001",
                "PORT001",
                valuationDate,
                50.0,
                contributions,
                ProcessingStatus.VALID,
                false,
                warnings,
                now
        );

        assertEquals("REQ001", response.getRequestId());
        assertEquals("PORT001", response.getPortfolioId());
        assertEquals(valuationDate, response.getValuationDate());
        assertEquals(50.0, response.getTotalContributionPct());
        assertEquals(1, response.getGroupContributions().size());
        assertEquals(ProcessingStatus.VALID, response.getStatus());
        assertFalse(response.isDegraded());
        assertEquals(now, response.getProcessedAt());
    }

    @Test
    void testAttributionResponseConstructorNoArgs() {
        AttributionResponse response = new AttributionResponse();
        assertNull(response.getRequestId());
        assertNull(response.getPortfolioId());
        assertNull(response.getValuationDate());
        assertNull(response.getTotalContributionPct());
        assertNull(response.getGroupContributions());
        assertNull(response.getStatus());
        assertFalse(response.isDegraded());
        assertNull(response.getWarnings());
        assertNull(response.getProcessedAt());
    }

    @Test
    void testAttributionResponseSettersAndGetters() {
        AttributionResponse response = new AttributionResponse();
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        Instant now = Instant.now();
        List<GroupContribution> contributions = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        warnings.add("Fallback pricing used");

        response.setRequestId("REQ002");
        response.setPortfolioId("PORT002");
        response.setValuationDate(valuationDate);
        response.setTotalContributionPct(45.5);
        response.setGroupContributions(contributions);
        response.setStatus(ProcessingStatus.DEGRADED);
        response.setDegraded(true);
        response.setWarnings(warnings);
        response.setProcessedAt(now);

        assertEquals("REQ002", response.getRequestId());
        assertEquals("PORT002", response.getPortfolioId());
        assertEquals(valuationDate, response.getValuationDate());
        assertEquals(45.5, response.getTotalContributionPct());
        assertEquals(ProcessingStatus.DEGRADED, response.getStatus());
        assertTrue(response.isDegraded());
        assertEquals(1, response.getWarnings().size());
        assertEquals(now, response.getProcessedAt());
    }

    @Test
    void testAttributionResponseWithDegradedStatus() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupContribution> contributions = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        warnings.add("Missing pricing for Tech");

        AttributionResponse response = new AttributionResponse(
                "REQ003",
                "PORT003",
                valuationDate,
                40.0,
                contributions,
                ProcessingStatus.DEGRADED,
                true,
                warnings,
                Instant.now()
        );

        assertTrue(response.isDegraded());
        assertEquals(ProcessingStatus.DEGRADED, response.getStatus());
        assertEquals(1, response.getWarnings().size());
    }

    @Test
    void testAttributionResponseWithReviewRequiredStatus() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupContribution> contributions = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        warnings.add("Missing pricing for Tech");
        warnings.add("Missing pricing for Finance");

        AttributionResponse response = new AttributionResponse(
                "REQ004",
                "PORT004",
                valuationDate,
                30.0,
                contributions,
                ProcessingStatus.REVIEW_REQUIRED,
                true,
                warnings,
                Instant.now()
        );

        assertEquals(ProcessingStatus.REVIEW_REQUIRED, response.getStatus());
        assertEquals(2, response.getWarnings().size());
    }

    @Test
    void testAttributionResponseEquality() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        Instant now = Instant.now();

        AttributionResponse response1 = new AttributionResponse(
                "REQ001",
                "PORT001",
                valuationDate,
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                now
        );

        AttributionResponse response2 = new AttributionResponse(
                "REQ001",
                "PORT001",
                valuationDate,
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                now
        );

        assertEquals(response1, response2);
    }

    @Test
    void testAttributionResponseToString() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        AttributionResponse response = new AttributionResponse(
                "REQ001",
                "PORT001",
                valuationDate,
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                Instant.now()
        );

        String toString = response.toString();
        assertNotNull(toString);
        assertTrue(toString.contains("REQ001"));
        assertTrue(toString.contains("PORT001"));
    }
}

