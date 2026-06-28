package com.example.portfolio.repository;
import com.example.portfolio.dto.AttributionResponse;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class RequestCache {
    private final Map<String, AttributionResponse> cache =
            new ConcurrentHashMap<>();

    public boolean contains(String requestId) {
        return cache.containsKey(requestId);
    }

    public AttributionResponse get(String requestId) {
        return cache.get(requestId);
    }

    public void save(String requestId, AttributionResponse response) {
        cache.put(requestId, response);
    }
    public void clear() {
        cache.clear();
    }
}
