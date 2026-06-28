package com.example.portfolio.dto;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AttributionRequestTest {

    @Test
    void testAttributionRequestConstructorWithAllFields() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 30.0, 10.0, null));

        AttributionRequest request = new AttributionRequest(
                "REQ001",
                "PORT001",
                valuationDate,
                groups,
                "USD",
                "user@example.com"
        );

        assertEquals("REQ001", request.getRequestId());
        assertEquals("PORT001", request.getPortfolioId());
        assertEquals(valuationDate, request.getValuationDate());
        assertEquals(3, request.getGroups().size());
        assertEquals("USD", request.getCurrency());
        assertEquals("user@example.com", request.getRequestedBy());
    }

    @Test
    void testAttributionRequestConstructorNoArgs() {
        AttributionRequest request = new AttributionRequest();
        assertNull(request.getRequestId());
        assertNull(request.getPortfolioId());
        assertNull(request.getValuationDate());
        assertNull(request.getGroups());
        assertNull(request.getCurrency());
        assertNull(request.getRequestedBy());
    }

    @Test
    void testAttributionRequestSettersAndGetters() {
        AttributionRequest request = new AttributionRequest();
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 50.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 50.0, 8.5, null));

        request.setRequestId("REQ002");
        request.setPortfolioId("PORT002");
        request.setValuationDate(valuationDate);
        request.setGroups(groups);
        request.setCurrency("EUR");
        request.setRequestedBy("admin@example.com");

        assertEquals("REQ002", request.getRequestId());
        assertEquals("PORT002", request.getPortfolioId());
        assertEquals(valuationDate, request.getValuationDate());
        assertEquals(2, request.getGroups().size());
        assertEquals("EUR", request.getCurrency());
        assertEquals("admin@example.com", request.getRequestedBy());
    }

    @Test
    void testAttributionRequestWithSingleGroup() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 100.0, 12.5, null));

        AttributionRequest request = new AttributionRequest(
                "REQ003",
                "PORT003",
                valuationDate,
                groups,
                "USD",
                "user@example.com"
        );

        assertEquals(1, request.getGroups().size());
    }

    @Test
    void testAttributionRequestEquality() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupRequest> groups1 = new ArrayList<>();
        groups1.add(new GroupRequest("Tech", 100.0, 12.5, null));

        List<GroupRequest> groups2 = new ArrayList<>();
        groups2.add(new GroupRequest("Tech", 100.0, 12.5, null));

        AttributionRequest request1 = new AttributionRequest("REQ001", "PORT001", valuationDate, groups1, "USD", "user@example.com");
        AttributionRequest request2 = new AttributionRequest("REQ001", "PORT001", valuationDate, groups2, "USD", "user@example.com");

        assertEquals(request1, request2);
    }

    @Test
    void testAttributionRequestInequality() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 100.0, 12.5, null));

        AttributionRequest request1 = new AttributionRequest("REQ001", "PORT001", valuationDate, groups, "USD", "user@example.com");
        AttributionRequest request2 = new AttributionRequest("REQ002", "PORT001", valuationDate, groups, "USD", "user@example.com");

        assertNotEquals(request1, request2);
    }

    @Test
    void testAttributionRequestToString() {
        LocalDate valuationDate = LocalDate.of(2026, 6, 28);
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 100.0, 12.5, null));

        AttributionRequest request = new AttributionRequest("REQ001", "PORT001", valuationDate, groups, "USD", "user@example.com");
        String toString = request.toString();

        assertNotNull(toString);
        assertTrue(toString.contains("REQ001"));
        assertTrue(toString.contains("PORT001"));
    }
}

