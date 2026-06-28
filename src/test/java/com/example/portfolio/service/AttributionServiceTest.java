package com.example.portfolio.service;

import com.example.portfolio.dto.AttributionRequest;
import com.example.portfolio.dto.AttributionResponse;
import com.example.portfolio.dto.GroupRequest;
import com.example.portfolio.enums.PricingMode;
import com.example.portfolio.enums.ProcessingStatus;
import com.example.portfolio.exception.InvalidInputException;
import com.example.portfolio.repository.RequestCache;
import com.example.portfolio.validation.WeightValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AttributionServiceTest {

    @Mock
    private PricingService pricingService;

    @Mock
    private WeightValidator weightValidator;

    @Mock
    private RequestCache requestCache;

    @InjectMocks
    private AttributionService attributionService;

    private AttributionRequest testRequest;

    @BeforeEach
    void setUp() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 30.0, 12.5, null));
        groups.add(new GroupRequest("Finance", 40.0, 8.5, null));
        groups.add(new GroupRequest("Energy", 30.0, 10.0, null));

        testRequest = new AttributionRequest(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                groups,
                "USD",
                "user@example.com"
        );
    }

    @Test
    void testCalculateAttributionValidCase() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doNothing().when(weightValidator).validate(testRequest.getGroups());
        when(pricingService.getReturn(testRequest.getGroups().get(0)))
                .thenReturn(new PricingService.PricingResult(12.5, PricingMode.PRIMARY));
        when(pricingService.getReturn(testRequest.getGroups().get(1)))
                .thenReturn(new PricingService.PricingResult(8.5, PricingMode.PRIMARY));
        when(pricingService.getReturn(testRequest.getGroups().get(2)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        assertNotNull(response);
        assertEquals("REQ001", response.getRequestId());
        assertEquals("PORT001", response.getPortfolioId());
        assertEquals(ProcessingStatus.VALID, response.getStatus());
        assertFalse(response.isDegraded());
        assertEquals(3, response.getGroupContributions().size());
        verify(requestCache).save(eq("REQ001"), any());
    }

    @Test
    void testCalculateAttributionWithIdempotency() {
        AttributionResponse cachedResponse = new AttributionResponse(
                "REQ001",
                "PORT001",
                LocalDate.of(2026, 6, 28),
                50.0,
                new ArrayList<>(),
                ProcessingStatus.VALID,
                false,
                new ArrayList<>(),
                null
        );

        when(requestCache.contains("REQ001")).thenReturn(true);
        when(requestCache.get("REQ001")).thenReturn(cachedResponse);

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        assertEquals(cachedResponse, response);
        verify(weightValidator, never()).validate(any());
        verify(pricingService, never()).getReturn(any());
    }

    @Test
    void testCalculateAttributionDegradedWithMissingPricing() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doNothing().when(weightValidator).validate(testRequest.getGroups());
        when(pricingService.getReturn(testRequest.getGroups().get(0)))
                .thenReturn(new PricingService.PricingResult(12.5, PricingMode.PRIMARY));
        when(pricingService.getReturn(testRequest.getGroups().get(1)))
                .thenReturn(new PricingService.PricingResult(null, null));
        when(pricingService.getReturn(testRequest.getGroups().get(2)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        assertTrue(response.isDegraded());
        assertEquals(ProcessingStatus.DEGRADED, response.getStatus());
        assertEquals(1, response.getWarnings().size());
        assertTrue(response.getWarnings().get(0).contains("Missing pricing"));
    }

    @Test
    void testCalculateAttributionReviewRequiredWithMultipleMissingPricings() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doNothing().when(weightValidator).validate(testRequest.getGroups());
        when(pricingService.getReturn(testRequest.getGroups().get(0)))
                .thenReturn(new PricingService.PricingResult(null, null));
        when(pricingService.getReturn(testRequest.getGroups().get(1)))
                .thenReturn(new PricingService.PricingResult(null, null));
        when(pricingService.getReturn(testRequest.getGroups().get(2)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        assertEquals(ProcessingStatus.REVIEW_REQUIRED, response.getStatus());
        assertEquals(2, response.getWarnings().size());
    }

    @Test
    void testCalculateAttributionWithFallbackPricing() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doNothing().when(weightValidator).validate(testRequest.getGroups());
        when(pricingService.getReturn(testRequest.getGroups().get(0)))
                .thenReturn(new PricingService.PricingResult(12.5, PricingMode.PRIMARY));
        when(pricingService.getReturn(testRequest.getGroups().get(1)))
                .thenReturn(new PricingService.PricingResult(8.0, PricingMode.FALLBACK_USED));
        when(pricingService.getReturn(testRequest.getGroups().get(2)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        assertEquals(ProcessingStatus.VALID, response.getStatus());
        assertFalse(response.isDegraded());
        assertEquals(1, response.getWarnings().size());
        assertTrue(response.getWarnings().get(0).contains("Fallback pricing"));
    }

    @Test
    void testCalculateAttributionContributionCalculation() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doNothing().when(weightValidator).validate(testRequest.getGroups());
        when(pricingService.getReturn(testRequest.getGroups().get(0)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));
        when(pricingService.getReturn(testRequest.getGroups().get(1)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));
        when(pricingService.getReturn(testRequest.getGroups().get(2)))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        double expectedContribution = (30.0 * 10.0 / 100) + (40.0 * 10.0 / 100) + (30.0 * 10.0 / 100);
        assertEquals(expectedContribution, response.getTotalContributionPct(), 0.01);
    }

    @Test
    void testCalculateAttributionValidationFailure() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doThrow(new InvalidInputException("Invalid weights"))
                .when(weightValidator).validate(testRequest.getGroups());

        assertThrows(InvalidInputException.class, () -> attributionService.calculateAttribution(testRequest));
        verify(pricingService, never()).getReturn(any());
    }

    @Test
    void testCalculateAttributionWithSingleGroup() {
        List<GroupRequest> groups = new ArrayList<>();
        groups.add(new GroupRequest("Tech", 100.0, 12.5, null));

        AttributionRequest singleGroupRequest = new AttributionRequest(
                "REQ002",
                "PORT002",
                LocalDate.of(2026, 6, 28),
                groups,
                "USD",
                "user@example.com"
        );

        when(requestCache.contains("REQ002")).thenReturn(false);
        doNothing().when(weightValidator).validate(groups);
        when(pricingService.getReturn(groups.get(0)))
                .thenReturn(new PricingService.PricingResult(12.5, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(singleGroupRequest);

        assertEquals(1, response.getGroupContributions().size());
        assertEquals(ProcessingStatus.VALID, response.getStatus());
    }

    @Test
    void testCalculateAttributionResponseHasProcessedAt() {
        when(requestCache.contains("REQ001")).thenReturn(false);
        doNothing().when(weightValidator).validate(testRequest.getGroups());
        when(pricingService.getReturn(any()))
                .thenReturn(new PricingService.PricingResult(10.0, PricingMode.PRIMARY));

        AttributionResponse response = attributionService.calculateAttribution(testRequest);

        assertNotNull(response.getProcessedAt());
    }
}

