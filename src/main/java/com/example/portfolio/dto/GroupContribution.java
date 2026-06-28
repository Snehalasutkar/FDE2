package com.example.portfolio.dto;

import com.example.portfolio.enums.PricingMode;
import com.example.portfolio.enums.ProcessingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
@Data
@NoArgsConstructor
public class GroupContribution {



    private String groupName;
    private Double contributionPct;
    private PricingMode pricingMode;

    public GroupContribution(String groupName,
                             Double contributionPct,
                             PricingMode pricingMode) {
        this.groupName = groupName;
        this.contributionPct = contributionPct;
        this.pricingMode = pricingMode;
    }
}

