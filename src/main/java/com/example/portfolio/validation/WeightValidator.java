package com.example.portfolio.validation;

import com.example.portfolio.dto.GroupRequest;
import com.example.portfolio.exception.InvalidInputException;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WeightValidator {


    public void validate(List<GroupRequest> groups) {

        double totalWeight = groups.stream()
                .mapToDouble(GroupRequest::getWeightPct)
                .sum();

        if (totalWeight < 99 || totalWeight > 101) {
            throw new InvalidInputException(
                    "Total portfolio weight must be between 99% and 101%. Current total: "
                            + totalWeight
            );
        }
    }

}
