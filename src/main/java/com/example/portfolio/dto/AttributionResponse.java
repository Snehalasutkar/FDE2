package com.example.portfolio.dto;

import com.example.portfolio.enums.ProcessingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributionResponse {
    private String requestId;

    private String portfolioId;

    private LocalDate valuationDate;

    private Double totalContributionPct;

    private List<GroupContribution> groupContributions;

    private ProcessingStatus status;

    private boolean degraded;

    private List<String> warnings;

    private Instant processedAt;
}
