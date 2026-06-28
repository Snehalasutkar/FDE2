package com.example.portfolio.controller;

import com.example.portfolio.dto.AttributionRequest;
import com.example.portfolio.dto.AttributionResponse;
import com.example.portfolio.dto.GroupContribution;
import com.example.portfolio.dto.GroupRequest;
import com.example.portfolio.enums.PricingMode;
import com.example.portfolio.enums.ProcessingStatus;
import com.example.portfolio.service.AttributionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AttributionController.class)
class AttributionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AttributionService attributionService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturn200WhenRequestIsValid() throws Exception {

        AttributionRequest request = new AttributionRequest(
                "REQ-101",
                "PF-1001",
                LocalDate.now(),
                List.of(
                        new GroupRequest("Equity", 60.0, 1.5, null),
                        new GroupRequest("Debt", 40.0, 0.5, null)
                ),
                "USD",
                "advisor01"
        );

        AttributionResponse response = new AttributionResponse(
                "REQ-101",
                "PF-1001",
                LocalDate.now(),
                1.10,
                List.of(
                        new GroupContribution(
                                "Equity",
                                0.90,
                                PricingMode.PRIMARY
                        ),
                        new GroupContribution(
                                "Debt",
                                0.20,
                                PricingMode.PRIMARY
                        )
                ),
                ProcessingStatus.VALID,
                false,
                List.of(),
                Instant.now()
        );

        Mockito.when(attributionService.calculateAttribution(Mockito.any()))
                .thenReturn(response);

        mockMvc.perform(post("/api/performance/attribution")
                        .contentType(APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.requestId").value("REQ-101"))
                .andExpect(jsonPath("$.portfolioId").value("PF-1001"))
                .andExpect(jsonPath("$.status").value("VALID"))
                .andExpect(jsonPath("$.degraded").value(false))
                .andExpect(jsonPath("$.groupContributions.length()").value(2));
    }
}