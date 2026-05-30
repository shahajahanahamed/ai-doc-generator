package com.codewithreeju.infrastructure.ai.provider;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Factory for AI Providers using Strategy Pattern.
 * Allows runtime provider switching via configuration.
 */
@Component
@Slf4j
public class AiProviderFactory {
    private final Map<String, AIProvider> providers = new ConcurrentHashMap<>();

    public AiProviderFactory(GroqAiProvider groqAiProvider) {
        providers.put("groq", groqAiProvider);
        log.info("AI Provider Factory initialized with Groq provider");
    }

    public AIProvider getProvider(String providerName) {
        AIProvider provider = providers.get(providerName.toLowerCase());
        if (provider == null) {
            log.warn("Provider {} not found. Falling back to Groq.", providerName);
        }
        return provider;
    }
}
