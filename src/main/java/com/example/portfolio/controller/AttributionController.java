package com.example.portfolio.controller;

import com.example.portfolio.dto.AttributionRequest;
import com.example.portfolio.dto.AttributionResponse;
import com.example.portfolio.service.AttributionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/performance")
@RequiredArgsConstructor
public class AttributionController {
    private final AttributionService attributionService;

    @PostMapping("/attribution")
    public ResponseEntity<AttributionResponse> calculateAttribution(
            @Valid @RequestBody AttributionRequest request) {

        return ResponseEntity.ok(
                attributionService.calculateAttribution(request)
        );
    }

}
