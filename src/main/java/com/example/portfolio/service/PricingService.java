package com.example.portfolio.service;
import com.example.portfolio.dto.GroupRequest;
import com.example.portfolio.enums.PricingMode;
import org.springframework.stereotype.Service;

@Service
public class PricingService {
    public PricingResult getReturn(GroupRequest group) {

        if (group.getReturnPct() != null) {
            return new PricingResult(group.getReturnPct(), PricingMode.PRIMARY);
        }

        if (group.getFallbackReturnPct() != null) {
            return new PricingResult(group.getFallbackReturnPct(), PricingMode.FALLBACK_USED);
        }

        return new PricingResult(null, null);
    }

    public record PricingResult(Double returnPct, PricingMode pricingMode) {
    }
}
