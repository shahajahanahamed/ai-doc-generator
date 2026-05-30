package com.codewithreeju.infrastructure.ai.provider.model;

import lombok.Builder;
/**
 * Immutable record for AI generation requests.
 * Uses Java 21 Record for clean, immutable data carrier.
 */
@Builder
public record AiRequest(
        String prompt,
        String model,
        double temperature,
        int maxTokens
) {

    public AiRequest {
        model = model == null ? "llama-3.1-8b-instruct" : model;
        temperature = temperature == 0 ? 0.7 : temperature;
        maxTokens = maxTokens == 0 ? 1024 : maxTokens;
    }
}