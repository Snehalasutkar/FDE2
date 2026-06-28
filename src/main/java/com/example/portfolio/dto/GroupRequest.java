package com.example.portfolio.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GroupRequest {
    @NotBlank(message = "Group name is required")
    private String groupName;

    @NotNull(message = "Weight percentage is required")
    private Double weightPct;

    // Can be null to simulate pricing failure
    private Double returnPct;

    // Optional fallback value
    private Double fallbackReturnPct;
}
