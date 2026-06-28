package com.example.portfolio.service;
import com.example.portfolio.dto.*;
import com.example.portfolio.enums.PricingMode;
import com.example.portfolio.enums.ProcessingStatus;
import com.example.portfolio.exception.InvalidInputException;
import com.example.portfolio.repository.RequestCache;
import com.example.portfolio.validation.WeightValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttributionService {
    private final PricingService pricingService;
    private final WeightValidator weightValidator;
    private final RequestCache requestCache;

    public AttributionResponse calculateAttribution(AttributionRequest request) {

        // Idempotency
        if (requestCache.contains(request.getRequestId())) {
            return requestCache.get(request.getRequestId());
        }

        weightValidator.validate(request.getGroups());

        List<GroupContribution> contributions = new ArrayList<>();
        List<String> warnings = new ArrayList<>();
        double totalContribution = 0;

        boolean degraded = false;
        int missingGroups = 0;

        for (GroupRequest group : request.getGroups()) {

            PricingService.PricingResult pricing =
                    pricingService.getReturn(group);

            if (pricing.returnPct() == null) {
                degraded = true;
                missingGroups++;
                warnings.add("Missing pricing for " + group.getGroupName());
                continue;
            }
            double contribution =
                    (group.getWeightPct() * pricing.returnPct()) / 100;

            totalContribution += contribution;

            if (pricing.pricingMode() == PricingMode.FALLBACK_USED) {
                warnings.add("Fallback pricing used for " + group.getGroupName());
            }

            contributions.add(
                    new GroupContribution(
                            group.getGroupName(),
                            contribution,
                            pricing.pricingMode()
                    )
            );
        }
        ProcessingStatus status;

        if (missingGroups > 1) {
            status = ProcessingStatus.REVIEW_REQUIRED;
        } else if (degraded) {
            status = ProcessingStatus.DEGRADED;
        } else {
            status = ProcessingStatus.VALID;
        }

        AttributionResponse response = new AttributionResponse();
        response.setRequestId(request.getRequestId());
        response.setPortfolioId(request.getPortfolioId());
        response.setValuationDate(request.getValuationDate());
        response.setTotalContributionPct(totalContribution);
        response.setGroupContributions(contributions);
        response.setStatus(status);
        response.setDegraded(degraded);
        response.setWarnings(warnings);
        response.setProcessedAt(Instant.now());

        requestCache.save(request.getRequestId(), response);

        return response;
    }
}
