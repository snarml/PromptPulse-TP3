package tn.isimm.promptpulse.dto;

/** Situation mensuelle d'un ingénieur. */
public record QuotaResponse(Long engineerId, String fullName, Long monthlyQuota, Long usedTokens,
        Long remainingTokens, double usagePercent, String status) {
}
