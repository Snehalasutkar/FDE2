package com.example.portfolio.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttributionRequest {

    @NotBlank
    private String requestId;

    @NotBlank
    private String portfolioId;

    @NotNull
    private LocalDate valuationDate;

    @NotEmpty
    @Valid
    private List<GroupRequest> groups;

    @NotBlank
    private String currency;

    @NotBlank
    private String requestedBy;
}

