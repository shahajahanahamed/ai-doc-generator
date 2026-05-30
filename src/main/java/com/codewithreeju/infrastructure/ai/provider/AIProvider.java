package com.codewithreeju.infrastructure.ai.provider;

import com.codewithreeju.infrastructure.ai.provider.model.AiRequest;
import com.codewithreeju.infrastructure.ai.provider.model.AiResponse;

/**
 * Strategy pattern interface for AI providers.
 * This abstraction allows seamless switching between different AI providers like Groq, OpenAI, Claude etc. without changing the business logic.
 * */
public interface AIProvider {
    /**
     * Generate content using the underlying LLM.
     * @param request structured AI request
     * @return AI response with generated text
     * */

    AiResponse generate(AiRequest request);

    /**
     * Get the name of the AI provider.
     * @return provider name
     * */
    String getProviderName();
}
