package tn.isimm.promptpulse.dto;

/** Corps JSON attendu par POST /api/usages. */
public record UsageRequest(Long engineerId, Long modelId, Integer inputTokens, Integer outputTokens,
        String purpose) {
}
