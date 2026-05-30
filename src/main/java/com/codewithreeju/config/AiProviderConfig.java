package com.codewithreeju.config;

import com.codewithreeju.infrastructure.ai.provider.AiProviderFactory;
import com.codewithreeju.infrastructure.ai.provider.GroqAiProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuration for AI Provider Abstraction.
 */
@Configuration
public class AiProviderConfig {

    @Bean
    public AiProviderFactory aiProviderFactory(GroqAiProvider groqAiProvider) {
        return new AiProviderFactory(groqAiProvider);
    }
}
