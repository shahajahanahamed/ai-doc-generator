package com.codewithreeju.infrastructure.ai.provider;

import com.codewithreeju.infrastructure.ai.provider.model.AiRequest;
import com.codewithreeju.infrastructure.ai.provider.model.AiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Groq AI Provider Implementation.
 * Currently a skeleton - full HTTP integration in Phase 3.
 */
@Component
public class GroqAiProvider implements AIProvider{
    private static final Logger log = LoggerFactory.getLogger(GroqAiProvider.class);

    @Value("${ai.groq.api-key:}")
    private String apiKey;

    @Override
    public AiResponse generate(AiRequest request) {
        log.info("Starting generation with Groq provider. Model: {}", request.model());
        // TODO: Full implementation with WebClient + Retry + Circuit Breaker in Phase 3

        log.warn("Groq provider is not fully implemented yet. Returning mock response.");

        return new AiResponse("This is a mock response from Groq. Full integration coming in Phase 3.", 150, "groq");
    }

    @Override
    public String getProviderName() {
        return "groq";
    }
}
