package com.codewithreeju.infrastructure.ai.provider.model;

import lombok.Builder;

/**
 * AI Response record.
 */
@Builder
public record AiResponse(
        String content,
        long tokensUsed,
        String provider
) {

}
